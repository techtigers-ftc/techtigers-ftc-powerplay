package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import java.util.HashMap;

import team.techtigers.ftc.core.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ArticulationProfile;

import org.firstinspires.ftc.teamcode.utils.ArmProfileBuilder;

public class ArmSubprocessor implements ISubprocessor<ArmInstructions> {
    private boolean isInAutoMode;
    private ElapsedTime timer;
    private ArticulationProfile profile;
    private String lastPos;
    private double[] outputValues;
    private final double SLIDE_POWER = 0.8;

    public ArmSubprocessor() {
        isInAutoMode = false;
        timer = new ElapsedTime();
        outputValues = new double[]{0.5, 0.18, 0.06, 0, SLIDE_POWER, 0};
        lastPos = "receive";
    }

    private void startProfile(String profileName) {
        profile = ArmProfileBuilder.createProfile(profileName);
        lastPos = profileName;
        timer.reset();
        isInAutoMode = true;
    }

    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public ArmInstructions process(State state) throws StatePropertyNotFoundException {
        if (!isInAutoMode) {
            outputValues[3] += state.getValue(StateKeys.ARM_CLAW_POS_CHANGE);
            outputValues[5] += state.getValue(StateKeys.ARM_SLIDE_POSITION_CHANGE);

            // TODO: Implement min and max values as constants
            outputValues[5] = Math.max(outputValues[5], 0);
            outputValues[5] = Math.min(outputValues[5], 1050);

            if (state.getValue(StateKeys.ARM_GOTO_POS_RECEIVE) == 1) {
                if (lastPos == "bottom_right_high" || lastPos == "bottom_right_high") {
                    startProfile("long_receive");
                } else {
                    startProfile("receive");
                }
            } else if (state.getValue(StateKeys.ARM_GOTO_TOP_RIGHT_MEDIUM) == 1) {
                startProfile("top_right_medium");
            } else if (state.getValue(StateKeys.ARM_GOTO_BOTTOM_RIGHT_HIGH) == 1) {
                startProfile("bottom_right_high");
            } else if (state.getValue(StateKeys.ARM_GOTO_TOP_LEFT_HIGH) == 1) {
                startProfile("top_left_high");

            } else if (state.getValue(StateKeys.ARM_ROTATION_POS) > 0) {
                startProfile("manual_rotation_right");
            } else if (state.getValue(StateKeys.ARM_ROTATION_POS) < 0) {
                startProfile("manual_rotation_left");

            } else if (state.getValue(StateKeys.ARM_BASE_POS) > 0) {
                startProfile("manual_base_forward");
            } else if (state.getValue(StateKeys.ARM_BASE_POS) < 0) {
                startProfile("manual_base_backward");

            } else if (state.getValue(StateKeys.ARM_JOINT_POS) > 0) {
                startProfile("manual_joint_forward");
            } else if (state.getValue(StateKeys.ARM_JOINT_POS) < 0) {
                startProfile("manual_joint_backward");
            }

        } else if (timer.seconds() > profile.getDuration()) {
            isInAutoMode = false;
        } else {
            HashMap<String, Double> profileState = profile.getOutputPowers(timer.seconds());

            outputValues[0] = profileState.containsKey("rotation")? profileState.get("rotation"): outputValues[0];
            outputValues[1] = profileState.containsKey("base")? profileState.get("base"): outputValues[1];
            outputValues[2] = profileState.containsKey("joint")? profileState.get("joint"): outputValues[2];
            outputValues[3] = profileState.containsKey("claw")? profileState.get("claw"): outputValues[3];
            outputValues[4] = profileState.containsKey("slidePower")? profileState.get("slidePower"): outputValues[4];
            outputValues[5] = profileState.containsKey("slidePosition")? profileState.get("slidePosition"): outputValues[5];
        }

        return ArmInstructions.createSetPowerInstructions(outputValues);
    }
}
