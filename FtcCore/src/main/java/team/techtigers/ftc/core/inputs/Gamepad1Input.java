package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class Gamepad1Input implements IInput  {
    private Gamepad gamepad;
    private double xpower;
    private double ypower;

    /**
     * @param gamepad
     */
    public Gamepad1Input(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    /**
     * This initializes the input.
     * @param state This is the State object that the values are initialized in.
     */
    @Override
    public void init(State state) {
        state.setValue("xpower", 0);
        state.setValue("ypower", 0);
    }

    /**
     * This updates the state with new drive powers and directions given input from the gamepad.
     * @param state
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double x = this.gamepad.left_stick_x;
        double y = this.gamepad.left_stick_y;
        state.setValue("xpower", x);
        state.setValue("ypower", y);
    }

}
