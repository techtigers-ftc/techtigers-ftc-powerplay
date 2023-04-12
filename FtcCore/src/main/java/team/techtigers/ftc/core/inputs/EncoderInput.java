package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Takes inputs from encoders and calculates the delta ticks, encoder velocity, and encoder acceleration
 */
public class EncoderInput implements IInput, IUseHardware {
    private double lastPos;
    private DcMotor encoder;
    private final StateKeys name;
    private TaggedLogger logger;
    private StateKeys velocityKey;
    private StateKeys accelerationKey;
    private final double prevTime;
    private double prevVelocity;
    //multiplying by gain (1.0188)
    private static final double X_CM_PER_TICK = 0.00134223318 * 1.01453 * 0.967;
    private final double Y_CM_PER_TICK = 0.00134223318 * 1.0279;

    /**
     * Initializes the last position and sets class variables
     *
     * @param name Name of the encoder
     */
    public EncoderInput(StateKeys name) {
        this.lastPos = 0;
        this.name = name;
        this.velocityKey = null;
        this.accelerationKey = null;
        this.prevTime = 0;
        this.prevVelocity = 0;
    }

    /**
     * Initializes the encoder value in state
     */
    @Override
    public void init(State state) {
        if (state == null) {
            throw new IllegalArgumentException("state is null");
        }
        state.setValue(name, encoder.getCurrentPosition() * X_CM_PER_TICK);
        if (velocityKey != null) {
            state.setValue(velocityKey, 0);
        }
        if (accelerationKey != null) {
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

        double position;

        if (name == StateKeys.DELTA_RIGHT_DIST || name == StateKeys.DELTA_LEFT_DIST) {
            position = encoder.getCurrentPosition() * X_CM_PER_TICK;
        } else {
            position = encoder.getCurrentPosition() * Y_CM_PER_TICK; //state.getValue(StateKeys.TUNER_PARAM_1));
        }

        double deltaDist = (position - lastPos);
        state.setValue(name, deltaDist);
        lastPos = position;

        if (velocityKey != null) {
            // compute velocity
            double currTime = state.getValue(StateKeys.TIME);
            double deltaTime = currTime - this.prevTime;
            double velocity = deltaDist / deltaTime;
            state.setValue(velocityKey, velocity);

            if (accelerationKey != null) {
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
     *
     * @param velocityKey the StateKey of the velocity for the encoder
     * @return this so that it is stackable
     */
    public EncoderInput captureVelocity(StateKeys velocityKey) {
        this.velocityKey = velocityKey;
        return this;
    }

    /**
     * Enables the class to record the acceleration of the robot
     *
     * @param accelerationKey the StateKey of the acceleration for the encoder
     * @return this so that it is stackable
     */
    public EncoderInput captureAcceleration(StateKeys accelerationKey) {
        this.accelerationKey = accelerationKey;
        return this;
    }

    @Override
    public Hardware[] getRequiredHardware() {

        if (name == StateKeys.DELTA_BACK_DIST) {
            return new Hardware[]{Hardware.BACK_ENCODER};
        }
        if (name == StateKeys.DELTA_RIGHT_DIST) {
            return new Hardware[]{Hardware.RIGHT_ENCODER};
        }
        if (name == StateKeys.DELTA_LEFT_DIST) {
            return new Hardware[]{Hardware.LEFT_ENCODER};
        }
        if (name == StateKeys.RIGHT_HORIZONTAL_SLIDE_POS) {
            return new Hardware[]{Hardware.RIGHT_HORIZONTAL_SLIDE};
        } else {
            return new Hardware[]{
                    Hardware.LEFT_ENCODER, Hardware.RIGHT_ENCODER, Hardware.BACK_ENCODER, Hardware.RIGHT_HORIZONTAL_SLIDE};
        }

    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        if (name == StateKeys.DELTA_BACK_DIST) {
            encoder = (DcMotor) hardwareManager.getHardware(Hardware.BACK_ENCODER);
        }
        if (name == StateKeys.DELTA_RIGHT_DIST) {
            encoder = (DcMotor) hardwareManager.getHardware(Hardware.RIGHT_ENCODER);
        }
        if (name == StateKeys.DELTA_LEFT_DIST) {
            encoder = (DcMotor) hardwareManager.getHardware(Hardware.LEFT_ENCODER);
        }
        if (name == StateKeys.RIGHT_HORIZONTAL_SLIDE_POS) {
            encoder = (DcMotor) hardwareManager.getHardware(Hardware.RIGHT_HORIZONTAL_SLIDE);
        }

    }
}
