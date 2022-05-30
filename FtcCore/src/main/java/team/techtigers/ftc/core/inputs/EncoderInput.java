package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;


public class EncoderInput implements IInput {
    private DcMotor motor;
    private String name;

    public EncoderInput(String name, DcMotor motor) {
    }

    @Override
    public void init(State state) {

    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
    }
}
