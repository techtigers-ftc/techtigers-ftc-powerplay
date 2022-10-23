package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class SlidesInput implements IInput {
    private Gamepad gamepad;

    public SlidesInput(Gamepad gamepad) {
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
