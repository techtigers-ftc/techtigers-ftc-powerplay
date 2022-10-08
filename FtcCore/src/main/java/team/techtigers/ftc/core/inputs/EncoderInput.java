package team.techtigers.ftc.core.inputs;

import android.util.Half;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Takes inputs from encoders and calculates the delta ticks since last update
 */
public class EncoderInput implements IInput {
    private double lastPos;
    private DcMotor encoder;
    private StateKeys name;
    private TaggedLogger logger;
    private double cmPerTick;

    /**
     * Initializes the last position and sets class variables
     *
     * @param name    Name of the encoder
     * @param encoder Encoder object
     */
    public EncoderInput(StateKeys name, DcMotor encoder, double wheelRadius, double encoderTicks) {
        if (encoder == null) {
            throw new IllegalArgumentException("Encoder Is null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Name Is null");
        }
        if (wheelRadius <= 0) {
            throw new IllegalArgumentException("Illegal wheel radius");
        }
        if (encoderTicks <= 0) {
            throw new IllegalArgumentException("Illegal encoder ticks");
        }
        this.encoder = encoder;
        this.lastPos = 0;
        this.name = name;
        this.cmPerTick = 2 * Math.PI * wheelRadius / encoderTicks;
    }

    /**
     * Initializes encoder with default wheel radius and encoder ticks
     *
     * @param name    Name of the encoder
     * @param encoder Encoder object
     */
    public EncoderInput(StateKeys name, DcMotor encoder) {
        this(name, encoder, 3, 8192);
    }

    /**
     * Initalizes the encoder value in state
     */
    @Override
    public void init(State state) {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        state.setValue(name, encoder.getCurrentPosition() * cmPerTick);
    }


    /**
     * Calculates delta ticks since last call and sets a property in state accordingly
     */
    @Override
    public void update(State state) {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        int position = -encoder.getCurrentPosition();
        if (name == StateKeys.DELTA_RIGHT_DIST) {
            position = -position;
        }
        state.setValue(name, (position - lastPos) * cmPerTick);
        lastPos = position;
    }
}
