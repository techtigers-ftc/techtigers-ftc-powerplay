package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import java.util.HashMap;

import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ArticulationProfile;

import org.firstinspires.ftc.teamcode.utils.ArmProfileBuilder;

/**
 * Subprocessor controlling the instructions to the arm
 */
public class ArmSubprocessor implements ISubprocessor<ArmInstructions> {
    private boolean isInAutoMode;
    private final ElapsedTime timer;
    private ArticulationProfile profile;
    private String lastPos;
    private final double[] outputValues;
    private static final double SLIDE_POWER = 0.85;

    /**
     * Initializes the arm subprocessor
     */
    public ArmSubprocessor() {
        isInAutoMode = false;
        timer = new ElapsedTime();
        outputValues = new double[]{0.5, 0.18, 0.125, 0, SLIDE_POWER, 0};
        lastPos = "receive";
    }

    /**
     * Overload to start an arm profile
     * @param profileName The name of the profile to be started
     */
    private void startProfile(String profileName) {
        startProfile(profileName, true);
    }

    /**
     * Function to start an arm profile
     * @param profileName The name of the profile to be started
     * @param recordPos Whether to record the position
     */
    private void startProfile(String profileName, boolean recordPos) {
        profile = ArmProfileBuilder.createProfile(profileName, outputValues);
        timer.reset();
        isInAutoMode = true;
        if (recordPos) {
            lastPos = profileName;
        }
    }

    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public ArmInstructions process(State state) throws StatePropertyNotFoundException {
        if (!isInAutoMode) {
            outputValues[5] += state.getValue(StateKeys.ARM_SLIDE_POSITION_CHANGE);

            if (state.getValue(StateKeys.ARM_CLAW_OPEN) == 1) {
                outputValues[3] = 0;
            } else if (state.getValue(StateKeys.ARM_CLAW_CLOSE) == 1) {
                outputValues[3] = 1;
            }

            if (state.getValue(StateKeys.ARM_GOTO_POS_RECEIVE) == 1) {
                if (lastPos.equals("bottom_right_high") || lastPos.equals("bottom_left_high")) {
                    startProfile("long_receive");
                } else {
                    startProfile("receive");
                }
            } else if (state.getValue(StateKeys.ARM_GOTO_TOP_RIGHT_MEDIUM) == 1) {
                startProfile("top_right_medium");
//            } else if (state.getValue(StateKeys.ARM_GOTO_BOTTOM_RIGHT_HIGH) == 1) {
//                startProfile("bottom_right_high");
            } else if (state.getValue(StateKeys.ARM_GOTO_TOP_LEFT_HIGH) == 1) {
                startProfile("top_left_high");

            } else if (state.getValue(StateKeys.ARM_GOTO_TOP_LEFT_MEDIUM) == 1) {
                startProfile("top_left_medium");
//            } else if (state.getValue(StateKeys.ARM_GOTO_BOTTOM_LEFT_HIGH) == 1) {
//                startProfile("bottom_left_high");
            } else if (state.getValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH) == 1) {
                startProfile("top_right_high");
// auto positions
            } else if (state.getValue(StateKeys.AUTO_RIGHT_POSITION) == 1) {
                startProfile("auto_right_position");
            } else if (state.getValue(StateKeys.AUTO_LEFT_POSITION) == 1) {
                startProfile("auto_left_position");

            } else if (state.getValue(StateKeys.ARM_ROTATION_POS) > 0) {
                startProfile("manual_rotation_right", false);
            } else if (state.getValue(StateKeys.ARM_ROTATION_POS) < 0) {
                startProfile("manual_rotation_left", false);

            } else if (state.getValue(StateKeys.ARM_BASE_POS) > 0) {
                startProfile("manual_base_forward", false);
            } else if (state.getValue(StateKeys.ARM_BASE_POS) < 0) {
                startProfile("manual_base_backward", false);

            } else if (state.getValue(StateKeys.ARM_JOINT_POS) > 0) {
                startProfile("manual_joint_forward", false);
            } else if (state.getValue(StateKeys.ARM_JOINT_POS) < 0) {
                startProfile("manual_joint_backward", false);
            }
        } else {
            HashMap<String, Double> profileState;

            if (timer.seconds() > profile.getDuration()) {
                isInAutoMode = false;
                profileState = profile.getFinalPosition();
            } else {
                profileState = profile.getOutputPowers(timer.seconds());
            }

            outputValues[0] = profileState.containsKey("rotation") ? profileState.get("rotation") : outputValues[0];
            outputValues[1] = profileState.containsKey("base") ? profileState.get("base") : outputValues[1];
            outputValues[2] = profileState.containsKey("joint") ? profileState.get("joint") : outputValues[2];
            outputValues[3] = profileState.containsKey("claw") ? profileState.get("claw") : outputValues[3];
            outputValues[4] = profileState.containsKey("slidePower") ? profileState.get("slidePower") : outputValues[4];
            outputValues[5] = profileState.containsKey("slidePosition") ? profileState.get("slidePosition") : outputValues[5];
        }

        // TODO: Implement min and max values as constants
        outputValues[5] = Math.max(outputValues[5], 0);
        outputValues[5] = Math.min(outputValues[5], 1050);

        return ArmInstructions.createSetPowerInstructions(outputValues);
    }
}
