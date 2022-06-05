package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;


public class EncoderInput implements IInput {
    /**
     * Takes inputs from encoders and calculates the delta ticks since last update
     */
    private double lastPos;
    private double actualPos;
    private DcMotor encoder;
    private String name;

    public EncoderInput(String name, DcMotor encoder) {
        this.encoder = encoder;
        lastPos=0;
        actualPos=0;
        this.name = name;
    }

    @Override
    public void init(State state) {

    }

    @Override
    /**
     * calculates delta ticks since last call and sets a property in state accordingly
     */
    public void update(State state) throws StatePropertyNotFoundException {
        lastPos = actualPos;
        actualPos = -encoder.getCurrentPosition();
        state.setValue(name, actualPos - lastPos);
    }
}
