package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Allows a motor to move to a certain position using a motion profile
 */
public class ContinuousServoAction implements IAction {
//    private

    /**
     * Initializes values for motion profile (Using default limit velocity and acceleration)
     *
     * @param distance The distance the profile will go
     * @param duration Duration that the profile will run
     */
    public ContinuousServoAction(double distance, double duration) {
        this(distance, duration, 0.5, 8);
    }

    /**
     * Initializes values for servo action
     */
    public ContinuousServoAction(double distance, double duration, double limitVelocity, double limitAcceleration) {

    }

    /**
     * Calculates the position of the servo at a given time
     *
     * @param time Current time in seconds
     * @param outputPowers The hashmap that the action sets powers in
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
//        double currentStep = Math.floor(time/ INTERVAL);
//        double position = Math.min(this.initialPosition + (currentStep * this.stepSize), targetPosition);
//        outServoActionputPowers.put(key, position);
    }

    /**
     * Returns duration for action in seconds
     *
     * @return The total duration of the action
     */
    @Override
    public double getDuration() {
        return 0;
    }
}
