package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 Sets the values for the intake servos
 */


public class IntakeInput implements IInput {
    private Gamepad gamepad;

    public IntakeInput(Gamepad gamepad){
        this.gamepad = gamepad;
        /**
         * Constructor for Intake Input
         *
         * @param gamepad The gamepad reference
         */
    }
    @Override
    public void init(State state){
        State.getInstance().setValue(StateKeys.INTAKE_POWER,0);
    }
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double power = (gamepad.dpad_up ? (1) : (0.5)) + (gamepad.dpad_down ? (-0.5): (0));
        State.getInstance().setValue(StateKeys.INTAKE_POWER,power);
    }
}
