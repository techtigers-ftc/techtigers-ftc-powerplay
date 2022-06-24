package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.hardware.Gamepad;
import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class GamepadInput implements IInput  {
    private Gamepad gamepad;
    private double y;
    private double x;

    /**
     * @param y is the y component of the
     * @param x
     */
    public GamepadInput(double y, double x) {
        this.y = y;
        this.x = x;
    }

    /**
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue("controllerx", 0);
        state.setValue("controllery", 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue("controllerx", gamepad.left_stick_x);
        state.setValue("controllery", gamepad.left_stick_y);
    }

}
