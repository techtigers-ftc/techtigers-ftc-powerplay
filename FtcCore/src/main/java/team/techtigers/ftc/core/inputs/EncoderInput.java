package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Takes inputs from encoders and calculates the delta ticks, encoder velocity, and encoder acceleration
 */
public class EncoderInput implements IInput {
    private double lastPos;
    private DcMotor encoder;
    private StateKeys name;
    private TaggedLogger logger;
    private double cmPerTick;
    private StateKeys velocityKey;
    private StateKeys accelerationKey;
    private double prevTime;
    private double prevVelocity;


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
        this.velocityKey = null;
        this.accelerationKey = null;
        this.prevTime = 0;
        this.prevVelocity = 0;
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
        if (velocityKey != null){
            state.setValue(velocityKey, 0);
        }
        if (accelerationKey != null){
            state.setValue(accelerationKey, 0);
        }
    }


    /**
     * Calculates delta position, velocity, and acceleration
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        int position = encoder.getCurrentPosition();
        double deltaDist = (position - lastPos) * cmPerTick;
        state.setValue(name, deltaDist);
        lastPos = position;

        if (velocityKey != null){
            // compute velocity
            double currTime = state.getValue(StateKeys.TIME);
            double deltaTime =  currTime - this.prevTime;
            double velocity = deltaDist / deltaTime;
            state.setValue(velocityKey, velocity);

            if (accelerationKey != null){
                // compute acceleration
                double deltaVelocity = velocity - prevVelocity;
                double acceleration = deltaVelocity / deltaTime;
                state.setValue(accelerationKey, acceleration);
                prevVelocity = velocity;
            }
        }
    }

    /**
     * Enables the class to record the velocity of the robot
     * @param velocityKey the StateKey of the velocity for the encoder
     * @return this so that it is stackable
     */
    public EncoderInput captureVelocity(StateKeys velocityKey){
        this.velocityKey = velocityKey;
        return this;
    }
    /**
     * Enables the class to record the acceleration of the robot
     * @param accelerationKey the StateKey of the acceleration for the encoder
     * @return this so that it is stackable
     */
    public EncoderInput captureAcceleration(StateKeys accelerationKey){
        this.accelerationKey = accelerationKey;
        return this;
    }
}
