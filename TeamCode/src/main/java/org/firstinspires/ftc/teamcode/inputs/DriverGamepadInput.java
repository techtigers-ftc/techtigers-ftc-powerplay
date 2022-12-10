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
public class DriverGamepadInput implements IInput {
    private final Gamepad gamepad;
    private double intakeSlidePos;

    /**
     * Initialize driver input using HardwareManager
     */
    public DriverGamepadInput(){
        HardwareManager hwManager = HardwareManager.getInstance();
        this.gamepad = hwManager.getGamepad1();
        this.intakeSlidePos = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
        state.setValue(StateKeys.INTAKE_GOTO_TRANSFER, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        intakeSlidePos += (-gamepad.left_trigger + gamepad.right_trigger) * 40;
        intakeSlidePos = Math.max(intakeSlidePos, 0);
        intakeSlidePos = Math.min(intakeSlidePos, 4400);

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, intakeSlidePos);

        state.setValue(StateKeys.DRIVE_POWER_X, gamepad.left_stick_x);
        state.setValue(StateKeys.DRIVE_POWER_Y, gamepad.left_stick_y);
        state.setValue(StateKeys.TURN_POWER, -gamepad.right_stick_x);

        state.setValue(StateKeys.INTAKE_GOTO_TRANSFER, gamepad.dpad_down? 1: 0);
        state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, gamepad.dpad_up? 1: 0);
    }
}
