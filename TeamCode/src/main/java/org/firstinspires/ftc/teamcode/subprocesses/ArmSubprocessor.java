package org.firstinspires.ftc.teamcode.subprocesses;

import android.os.Build;

import androidx.annotation.RequiresApi;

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
    private final double SLIDE_HOLD_POSITION = 0.0005;

    public ArmSubprocessor() {
        isInAutoMode = false;
        timer = new ElapsedTime();
        outputValues = new double[]{0.5, 0, 0, 0, 0};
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
            outputValues[3] = state.getValue(StateKeys.ARM_CLAW_POS);
            outputValues[4] = state.getValue(StateKeys.ARM_SLIDE_POWER);

            System.out.println(state.getValue(StateKeys.ARM_EXTENSION_POS));
            System.out.println("-----------------------------------------------");

            if (state.getValue(StateKeys.ARM_GOTO_POS_RECEIVE) == 1) {
                startProfile("receive");
            } else if (state.getValue(StateKeys.ARM_GOTO_POS_DROP_HIGH) == 1) {
                startProfile("drop_high");

            } else if (state.getValue(StateKeys.ARM_ROTATION_POS) > 0) {
                startProfile("manual_rotation_right");
            } else if (state.getValue(StateKeys.ARM_ROTATION_POS) < 0) {
                startProfile("manual_rotation_left");

            } else if (state.getValue(StateKeys.ARM_EXTENSION_POS) > 0) {
                startProfile("manual_extension_forward");
            } else if (state.getValue(StateKeys.ARM_EXTENSION_POS) < 0) {
                startProfile("manual_extension_backward");

            } else {
                // TODO: Handle manual controls for arm servos

//                System.out.println(outputValues[1]);
//                System.out.println(outputValues[2]);

//                return new ArmInstructions(outputValues);
            }
        } else if (timer.seconds() > profile.getDuration()) {
            isInAutoMode = false;
        } else {
//            System.out.println("-----------------------------------------------");

            HashMap<String, Double> profileState = profile.getOutputPowers(timer.seconds());
            outputValues[0] = profileState.containsKey("rotation")? profileState.get("rotation"): outputValues[0];
            outputValues[1] = profileState.containsKey("base")? profileState.get("base"): outputValues[1];
            outputValues[2] = profileState.containsKey("joint")? profileState.get("joint"): outputValues[2];
            outputValues[3] = profileState.containsKey("claw")? profileState.get("claw"): outputValues[3];
        }
//&& state.getValue(StateKeys.RIGHT_ARM_SLIDE_POS)*3 > 3
        if (state.getValue(StateKeys.ARM_SLIDE_POWER) == 0) {
            outputValues[4] = SLIDE_HOLD_POSITION;
        } else if (outputValues[4] < 0) {
            outputValues[4] = outputValues[4]/5.0;
        }
        return new ArmInstructions(outputValues);
    }
}
