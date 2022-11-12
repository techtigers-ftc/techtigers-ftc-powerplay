package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Takes inputs from encoders and calculates the delta ticks since last update
 */
public class EncoderInput implements IInput {
    private double position = 0;
    private double lastPosition = 0;
    private double lastVelocity = 0;
    private double velocity = 0;
    private double acceleration = 0;
    private double time = 0;
    private double lastTime = 0;
    private DcMotor encoder;
    StateKeys positionKey, velocityKey, accelerationKey;
    private TaggedLogger logger;
    private double cmPerTick;


    /**
     * Initializes the last position and sets class variables
     *
     * @param positionKey The key used for position
     * @param velocityKey The key used for velocity
     * @param accelerationKey The key used for acceleration
     * @param encoder The encoder used
     * @param wheelRadius The radius of the wheel
     * @param encoderTicks The amount of ticks per centimeter
     */
    public EncoderInput(StateKeys positionKey, StateKeys velocityKey, StateKeys accelerationKey, DcMotor encoder, double wheelRadius, double encoderTicks) {
        if (encoder == null) {
            throw new IllegalArgumentException("Encoder Is null");
        }
        if (positionKey == null) {
            throw new IllegalArgumentException("Name Is null");
        }
        if (wheelRadius <= 0) {
            throw new IllegalArgumentException("Illegal wheel radius");
        }
        if (encoderTicks <= 0) {
            throw new IllegalArgumentException("Illegal encoder ticks");
        }
        this.encoder = encoder;
        this.lastPosition = 0;
        this.positionKey = positionKey;
        this.velocityKey = velocityKey;
        this.accelerationKey = accelerationKey;
        this.cmPerTick = 2 * Math.PI * wheelRadius / encoderTicks;
    }

    /**
     * Initializes encoder with default wheel radius and encoder ticks
     *
     * @param positionKey
     * @param velocityKey
     * @param accelerationKey
     * @param encoder
     */
    public EncoderInput(StateKeys positionKey, StateKeys velocityKey, StateKeys accelerationKey, DcMotor encoder) {
        this(positionKey, velocityKey, accelerationKey, encoder, 3, 8192);
    }

    /**
     * Initializes the encoder value in state
     */
    @Override
    public void init(State state) {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        state.setValue(this.positionKey, this.encoder.getCurrentPosition() * this.cmPerTick);
        state.setValue(this.velocityKey, 0);
        state.setValue(this.accelerationKey, 0);
    }


    /**
     * Calculates delta ticks since last call and sets a property in state accordingly
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        this.lastTime = this.time;

        this.time = state.getValue(StateKeys.TIME);
        double timeDelta = this.time - this.lastTime;

        this.lastPosition = this.position;
        this.position = -this.encoder.getCurrentPosition();
        if (this.positionKey == StateKeys.RIGHT_ENCODER_POSITION) {
            this.position = -this.position;
        }
        state.setValue(this.positionKey, this.position * this.cmPerTick);

        this.lastVelocity = this.velocity;
        this.velocity = (this.position - this.lastPosition)/timeDelta;

        this.acceleration = (this.velocity - this.lastVelocity)/timeDelta;

        state.setValue(this.positionKey, this.position);
        state.setValue(this.velocityKey, this.velocity);
        state.setValue(this.accelerationKey, this.acceleration);
    }
}
