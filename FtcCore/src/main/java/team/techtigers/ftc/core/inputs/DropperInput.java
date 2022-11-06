package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Sets the gamepad values to dropper servo values
 */
public class DropperInput implements IInput {
    private Gamepad gamepad;

    /**
     * Constructor for Dropper Input
     *
     * @param gamepad The gamepad reference
     */
    public DropperInput(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DROPPER_ROTATION, 0);
        state.setValue(StateKeys.DROPPER_EXTENSION, 0);
        state.setValue(StateKeys.DROPPER_CLAW, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        // TODO: Implement code to set the dropper servo values
    }

}
