package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.utils.IntakeProfileBuilder;

import java.util.HashMap;

import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ArticulationProfile;

/**
 The subprocessor controlling the intake instructions
 */
public class IntakeSubprocessor implements ISubprocessor<IntakeInstructions> {
    private ArticulationProfile profile;
    private final ElapsedTime timer;
    private boolean isInAutoMode;
    private final double[] outputPowers;
    private String profileName;

    private final double SLIDE_POWER = 0.75;

    /**
     * Initializes the Intake Subprocessor
     */
    public IntakeSubprocessor() {
        timer = new ElapsedTime();
        profile = null;
        isInAutoMode = false;
        outputPowers = new double[] {SLIDE_POWER, 0, 0};
        profileName = "none";
    }

    /**
     * Function to start an intake profile
     * @param profileName The name of the profile to be started
     */
    private void startProfile(String profileName) {
        profile = IntakeProfileBuilder.createProfile(profileName);
        timer.reset();
        this.profileName = profileName;
        isInAutoMode = true;
    }

    /**
     * Performs the subprocess' task every cycle
     *
     * @param state The state object used to get the slide motor velocities
     */
    public IntakeInstructions process(State state) throws StatePropertyNotFoundException{
        if (!isInAutoMode) {
            outputPowers[0] = SLIDE_POWER;
            outputPowers[1] += state.getValue(StateKeys.INTAKE_SLIDE_POSITION);
            outputPowers[1] = Math.max(outputPowers[1], 0);
            outputPowers[1] = Math.min(outputPowers[1], 1150);

            outputPowers[2] = state.getValue(StateKeys.INTAKE_SPINNER_POWER);

            if (state.getValue(StateKeys.INTAKE_GOTO_RECEIVE) == 2) {
                profileName = "none";
            }

            if (profileName.equals("receive")) {
                outputPowers[2] = 0;
            }

            if (state.getValue(StateKeys.INTAKE_GOTO_TRANSFER) == 1) {
                startProfile("transfer");
            } else if (state.getValue(StateKeys.INTAKE_GOTO_RECEIVE) == 1){
                startProfile("receive");
            }
        } else {
            HashMap<String, Double> profileState;
            if (timer.seconds() > profile.getDuration()) {
                isInAutoMode = false;
                profileState = profile.getFinalPosition();
            } else {
                profileState = profile.getOutputPowers(timer.seconds());
            }

            outputPowers[0] = SLIDE_POWER;
            outputPowers[1] = profileState.containsKey("slides")? profileState.get("slides"): outputPowers[1];
            outputPowers[2] = profileState.containsKey("spinner")? profileState.get("spinner"): outputPowers[2];
        }

        return new IntakeInstructions(outputPowers);
    }
}