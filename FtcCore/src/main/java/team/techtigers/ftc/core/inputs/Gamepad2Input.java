package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.hardware.Gamepad;
import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;


/**
 * Template class for gamepad 2
 */
public class Gamepad2Input implements IInput {
    private Gamepad gamepad;

    /**
     * @param gamepad
     */
    public Gamepad2Input(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    /**
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {}

    /**
     * @param state
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {}
}
