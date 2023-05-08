package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.utils.IntakeProfileBuilder;
import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import java.util.HashMap;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * The subprocessor controlling the intake instructions
 */
public class IntakeSubprocessor extends BaseSubprocessor<IntakeInstructions> {
    private String profileName;
    private int lastReceive;
    private boolean isAuto;

    private final double SLIDE_POWER;

    public IntakeSubprocessor() {
        this(false);
    }

    /**
     * Initializes the Intake Subprocessor
     */
    public IntakeSubprocessor(boolean isAuto) {
        this.isAuto = isAuto;
        SLIDE_POWER = 1;

        timer = new ElapsedTime();
        profile = null;
        // Slide Power, Slide Position, Intake Servo, Intake Claw
        // 0.25
        outputValues = new double[]{SLIDE_POWER, 0, 0.4, 0};
        profileName = "tuck";
        lastReceive = 0;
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

    /**
     * Function to start a receive profile
     *
     * @param height The height of the intended receive
     */
    private void startReceiveProfile(int height) {
        if (isAuto) {
            profile = IntakeProfileBuilder.createAutoReceiveProfile(height);
        } else {
            profile = IntakeProfileBuilder.createGrabProfile();
        }
        timer.reset();
        this.profileName = "receive";
        this.lastReceive = height;
    }

    @Override
    protected void checkCommands(State state) throws StatePropertyNotFoundException {
        outputValues[0] = SLIDE_POWER;

        outputValues[1] += state.getValue(StateKeys.INTAKE_SLIDE_POSITION);
        if (state.getValue(StateKeys.HORIZONTAL_SAFE_TOGGLE) == 0) {
            outputValues[1] = Math.max(outputValues[1], SlideConstants.HORIZONTAL_SLIDE_MIN_TICKS);
            outputValues[1] = Math.min(outputValues[1], SlideConstants.HORIZONTAL_SLIDE_MAX_TICKS);
        }

        outputValues[2] += state.getValue(StateKeys.INTAKE_SERVO_POS);
        outputValues[2] = Math.max(outputValues[2], 0);
        outputValues[2] = Math.min(outputValues[2], 1);

        outputValues[3] = state.getValue(StateKeys.INTAKE_CLAW);
        outputValues[3] = Math.max(outputValues[3], 0);
        outputValues[3] = Math.min(outputValues[3], 1);

        if (profileName == "receive" || profileName == "ground_transfer") {
            state.setValue(StateKeys.IS_INTAKE_TUCKED, 1);
        } else {
            state.setValue(StateKeys.IS_INTAKE_TUCKED, 0);
        }

        if (state.getValue(StateKeys.INTAKE_GOTO_POS) == 1
                && (state.getValue(StateKeys.IS_ARM_DROPPING) == 0 || isAuto)) {
            if (isAuto) {
                startProfile("speed_tuck");
            } else {
                startProfile("tuck");
            }
        } else if (state.getValue(StateKeys.INTAKE_GOTO_POS) == 1.5) {
            startProfile("half-tuck");
        } else if (state.getValue(StateKeys.INTAKE_GOTO_POS) == 2) {
            if (!isAuto) {
                startProfile("ground_transfer");
            } else {
                startProfile("auto_transfer");
            }
        } else if (state.getValue(StateKeys.INTAKE_GOTO_POS) == 3) {
            // was standby
            startProfile("out_da_way");
        } else if (state.getValue(StateKeys.INTAKE_GROUND_POS) == 1) {
            startProfile("ground_position");
        } else if (state.getValue(StateKeys.INTAKE_GOTO_POS) == 5) {
            startProfile("powerstack_position");
        } else if (state.getValue(StateKeys.INTAKE_GOTO_RECEIVE) != 0) {
            startReceiveProfile((int) state.getValue(StateKeys.INTAKE_GOTO_RECEIVE));
        } else if (state.getValue(StateKeys.START_ROBOT_IK_PROFILE) == 3 ||
                state.getValue(StateKeys.START_ROBOT_IK_PROFILE) == 2) {
            if (state.getValue(StateKeys.IS_INTAKE_TUCKED) == 1 && !isAuto) {
                startProfile("out_da_way");
//                startReceiveProfile(1);
            }
        }

    }

    @Override
    protected void setProfileValues(HashMap<String, Double> profileState) {
        outputValues[0] = profileState.containsKey("slide_power") ? profileState.get("slide_power") : outputValues[0];
        outputValues[1] = profileState.containsKey("slides") ? profileState.get("slides") : outputValues[1];
        outputValues[2] = profileState.containsKey("intake") ? profileState.get("intake") : outputValues[2];
        outputValues[3] = profileState.containsKey("claw") ? profileState.get("claw") : outputValues[3];
    }

    @Override
    protected IntakeInstructions getInstructions() {
        return IntakeInstructions.createPowerInstructions(outputValues);
    }

    @Override
    protected boolean cancel(State state) throws StatePropertyNotFoundException {
        return state.getValue(StateKeys.DRIVER_CANCEL) == 1;
    }
}