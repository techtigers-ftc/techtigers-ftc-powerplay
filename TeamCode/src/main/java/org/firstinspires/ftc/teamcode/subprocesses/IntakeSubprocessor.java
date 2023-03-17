package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.utils.IntakeProfileBuilder;
import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import java.util.HashMap;

import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ActionProfile;

/**
 * The subprocessor controlling the intake instructions
 */
public class IntakeSubprocessor extends BaseSubprocessor<IntakeInstructions> {
    private String profileName;

    private final double SLIDE_POWER = 0.75;

    /**
     * Initializes the Intake Subprocessor
     */
    public IntakeSubprocessor() {
        timer = new ElapsedTime();
        profile = null;
        outputValues = new double[]{SLIDE_POWER, 0, 0};
        profileName = "none";
    }

    /**
     * Function to start an intake profile
     *
     * @param profileName The name of the profile to be started
     */
    private void startProfile(String profileName) {
        profile = IntakeProfileBuilder.createProfile(profileName);
        timer.reset();
        this.profileName = profileName;
    }

    @Override
    protected void checkCommands(State state) throws StatePropertyNotFoundException {
        outputValues[0] = SLIDE_POWER;
        outputValues[1] += state.getValue(StateKeys.INTAKE_SLIDE_POSITION);
        outputValues[1] = Math.max(outputValues[1], SlideConstants.HORIZONTAL_SLIDE_MIN_TICKS);
        outputValues[1] = Math.min(outputValues[1], SlideConstants.HORIZONTAL_SLIDE_MAX_TICKS);

        outputValues[2] = state.getValue(StateKeys.INTAKE_SPINNER_POWER);

        if (state.getValue(StateKeys.INTAKE_GOTO_RECEIVE) == 2) {
            profileName = "none";
        }

        if (profileName.equals("receive")) {
            outputValues[2] = 0;
        }

        if (state.getValue(StateKeys.INTAKE_GOTO_TRANSFER) == 1) {
            startProfile("transfer");
        } else if (state.getValue(StateKeys.INTAKE_GOTO_RECEIVE) == 1) {
            startProfile("receive");
        }
    }

    @Override
    protected void setProfileValues(HashMap<String, Double> profileState) {
        outputValues[0] = SLIDE_POWER;
        outputValues[1] = profileState.containsKey("slides") ? profileState.get("slides") : outputValues[1];
        outputValues[2] = profileState.containsKey("spinner") ? profileState.get("spinner") : outputValues[2];
    }

    @Override
    protected IntakeInstructions getInstructions() {
        return IntakeInstructions.createPowerInstructions(outputValues);
    }

    @Override
    protected boolean cancel(State state) throws StatePropertyNotFoundException {
        return state.getValue(StateKeys.DRIVER_CANCEL) == 1 ? true : false;
    }
}