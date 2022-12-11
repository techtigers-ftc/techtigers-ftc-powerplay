package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Input for driver controller
 */
public class ManipulatorGamepadInput implements IInput {
    private Gamepad gamepad;
    private double armSlidePos;

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(){
        HardwareManager hwManager = HardwareManager.getInstance();
        this.gamepad = hwManager.getGamepad2();
        this.armSlidePos = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_GOTO_POS_RECEIVE, 0);
        state.setValue(StateKeys.ARM_DROP_BOTTOM_RIGHT_HIGH, 0);
        state.setValue(StateKeys.ARM_ROTATION_POS, 0.5);
        state.setValue(StateKeys.ARM_BASE_POS, 0);
        state.setValue(StateKeys.ARM_JOINT_POS, 0);
        state.setValue(StateKeys.ARM_CLAW_POS, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue(StateKeys.ARM_ROTATION_POS, gamepad.right_stick_x);
        state.setValue(StateKeys.ARM_BASE_POS, gamepad.left_stick_y);
        if (gamepad.right_bumper) {
            state.setValue(StateKeys.ARM_JOINT_POS, 1);
        } else if (gamepad.left_bumper) {
            state.setValue(StateKeys.ARM_JOINT_POS, -1);
        } else {
            state.setValue(StateKeys.ARM_JOINT_POS, 0);
        }

        armSlidePos += (-gamepad.left_trigger + gamepad.right_trigger) * 20;
        armSlidePos = Math.max(armSlidePos, 0);
        armSlidePos = Math.min(armSlidePos, 1000);

        state.setValue(StateKeys.ARM_SLIDE_POSITION, armSlidePos);

        if (gamepad.a) {
            state.setValue(StateKeys.ARM_CLAW_POS, 1);
        } else if (gamepad.b) {
            state.setValue(StateKeys.ARM_CLAW_POS, 0);
        }

        if (gamepad.dpad_down) {
            state.setValue(StateKeys.ARM_GOTO_POS_RECEIVE, 1);
            state.setValue(StateKeys.ARM_CLAW_POS, 0);
        } else {
            state.setValue(StateKeys.ARM_GOTO_POS_RECEIVE, 0);
        }

        if (gamepad.dpad_up) {
            state.setValue(StateKeys.ARM_DROP_BOTTOM_RIGHT_HIGH, 1);
            state.setValue(StateKeys.ARM_CLAW_POS, 1);
        } else {
            state.setValue(StateKeys.ARM_DROP_BOTTOM_RIGHT_HIGH, 0);
        }
    }
}
