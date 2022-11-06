package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class DropperSlidesInput implements IInput {
    private Gamepad gamepad;

    public DropperSlidesInput(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    @Override
    public void init(State state) {
        State.getInstance().setValue(StateKeys.SLIDE_POWER, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double power = -gamepad.left_trigger + gamepad.right_trigger;

        State.getInstance().setValue(StateKeys.SLIDE_POWER, power);
    }
}
