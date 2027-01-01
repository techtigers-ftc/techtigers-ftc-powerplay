package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Localizes the robot using multiple sources (Deadwheels, IMU, Camera)
 */
public class CombinedLocalizer implements IInput {
    double initialX;
    double initialY;
    double initalHeading;
    private double prevX = 0;
    private double prevY = 0;
    private double prevVelocityX = 0;
    private double prevVelocityY = 0;
    private double prevTime = 0;
    private StateKeys velocityKeyX;
    private StateKeys velocityKeyY;
    private StateKeys accelerationKeyX;
    private StateKeys accelerationKeyY;

    public CombinedLocalizer(double initialX, double initialY, double initalHeading) {
        this.initalHeading = initalHeading;
        this.initialX = initialX;
        this.initialY = initialY;
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        return;
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.ROBOT_X, initialX);
        state.setValue(StateKeys.ROBOT_Y, initialY);
        state.setValue(StateKeys.ROBOT_HEADING, initalHeading);
        state.setValue(StateKeys.IS_LEFT_CAMERA_DETECTING, 0);
        state.setValue(StateKeys.IS_RIGHT_CAMERA_DETECTING, 0);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        int divisor = 0;
        double x = 0;
        double y = 0;

//        if (state.getValue(StateKeys.IS_LEFT_CAMERA_DETECTING) == 1){
//            x = x + state.getValue(StateKeys.LEFT_CAM_ROBOT_X);
//            y = y + state.getValue(StateKeys.LEFT_CAM_ROBOT_Y);
//
//            divisor++;
//        } else if (state.getValue(StateKeys.IS_RIGHT_CAMERA_DETECTING) == 1){
//            x = x + state.getValue(StateKeys.RIGHT_CAM_ROBOT_X);
//            y = y + state.getValue(StateKeys.RIGHT_CAM_ROBOT_Y);
//
//            divisor++;
//        }

        x = x + state.getValue(StateKeys.DEADWHEEL_ROBOT_X);
        y = y + state.getValue(StateKeys.DEADWHEEL_ROBOT_Y);
        divisor++;

        state.setValue(StateKeys.ROBOT_X, x / divisor);
        state.setValue(StateKeys.ROBOT_Y, y / divisor);

        double finalHeading = state.getValue(StateKeys.DEADWHEEL_ROBOT_HEADING);

        state.setValue(StateKeys.ROBOT_HEADING, finalHeading);

        if (this.velocityKeyX != null) {
            double currTime = state.getValue(StateKeys.TIME);
            double elapsedTime = currTime - this.prevTime;
            double currX = state.getValue(StateKeys.ROBOT_X);
            double currY = state.getValue(StateKeys.ROBOT_Y);

            double currVelocityX = (currX - this.prevX) / elapsedTime;
            double currVelocityY = (currY - this.prevY) / elapsedTime;

            state.setValue(this.velocityKeyX, currVelocityX);
            state.setValue(this.velocityKeyY, currVelocityY);

            this.prevX = currX;
            this.prevY = currY;
            this.prevTime = currTime;

            if (this.accelerationKeyX != null) {
                elapsedTime = currTime - this.prevTime;

                state.setValue(this.accelerationKeyX, (currVelocityX - prevVelocityX) / elapsedTime);
                state.setValue(this.accelerationKeyY, (currVelocityY - prevVelocityY) / elapsedTime);
                this.prevVelocityX = currVelocityX;
                this.prevVelocityY = currVelocityY;
            }

        }
    }

    /**
     * Enables the class to record the velocity of the robot
     *
     * @param velocityKeyX the StateKey of the velocity for the robot
     * @return this so that it is stackable
     */
    public CombinedLocalizer captureVelocity(StateKeys velocityKeyX, StateKeys velocityKeyY) {
        this.velocityKeyX = velocityKeyX;
        this.velocityKeyY = velocityKeyY;
        return this;
    }

    /**
     * Enables the class to record the acceleration of the robot
     *
     * @param accelerationKeyX the StateKey of the acceleration for the robot
     * @return this so that it is stackable
     */
    public CombinedLocalizer captureAcceleration(StateKeys accelerationKeyX, StateKeys accelerationKeyY) {
        this.accelerationKeyX = accelerationKeyX;
        this.accelerationKeyY = accelerationKeyY;
        return this;
    }
}
