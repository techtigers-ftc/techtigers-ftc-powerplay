package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Takes inputs from encoders and calculates the delta ticks since last update
 */
public class EncoderInput implements IInput {
    private double lastPos;
    private DcMotor encoder;
    private String name;

    /**
     * Initializes the last position and sets class variables
     * @param name name of the encoder
     * @param encoder encoder object
     */
    public EncoderInput(String name, DcMotor encoder) {
        this.encoder = encoder;
        lastPos=0;
        this.name = name;
    }

    @Override
    public void init(State state) {
        state.setValue(name, 0);
    }

    @Override
    /**
     * Calculates delta ticks since last call and sets a property in state accordingly
     */
    public void update(State state) throws StatePropertyNotFoundException {
        int actualPos = -encoder.getCurrentPosition();
        state.setValue(name, actualPos - lastPos);
        lastPos = -encoder.getCurrentPosition();
    }
}
