package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class Gamepad1Input implements IInput {
    private Gamepad gamepad;

    /**
     * @param gamepad
     */
    public Gamepad1Input(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    @Override
    public void init(State state) {
        state.setValue("xpower", 0);
        state.setValue("ypower", 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double x = this.gamepad.left_stick_x;
        double y = this.gamepad.left_stick_y;
        state.setValue("xpower", x);
        state.setValue("ypower", y);
    }

}
