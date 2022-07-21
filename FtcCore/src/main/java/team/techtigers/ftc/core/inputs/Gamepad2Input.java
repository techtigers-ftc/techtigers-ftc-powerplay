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
     * Constructor for Gamepad Input
     * @param gamepad The gamepad reference
     */
    public Gamepad2Input(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    @Override
    public void init(State state) {}

    @Override
    public void update(State state) throws StatePropertyNotFoundException {}
}
