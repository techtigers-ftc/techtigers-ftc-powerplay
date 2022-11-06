package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Input for the intake slides
 */
public class IntakeSlidesInput implements IInput {
    private Gamepad gamepad;

    public IntakeSlidesInput(Gamepad gamepad){
        this.gamepad = gamepad;
    }
    @Override
    public void init(State state) {
        State.getInstance().setValue(StateKeys.INTAKE_SLIDE_POWER,0);

    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double power = (gamepad.right_bumper ? (1) : (0)) + (gamepad.left_bumper ? (-1) : (0));

        State.getInstance().setValue(StateKeys.INTAKE_SLIDE_POWER,power);
    }
}
