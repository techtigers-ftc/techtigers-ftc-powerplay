package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Sets the gamepad values to drive and turn powers
 */
public class DriverInput implements IInput {
    private Gamepad gamepad;

    /**
     * Constructor for Driver Input
     *
     * @param gamepad The gamepad reference
     */
    public DriverInput(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double leftX = this.gamepad.left_stick_x;
        double leftY = this.gamepad.left_stick_y;
        double rightX = this.gamepad.right_stick_x;

        state.setValue(StateKeys.DRIVE_POWER_X, -leftX);
        state.setValue(StateKeys.DRIVE_POWER_Y, leftY);
        state.setValue(StateKeys.TURN_POWER, -rightX);
    }

}
