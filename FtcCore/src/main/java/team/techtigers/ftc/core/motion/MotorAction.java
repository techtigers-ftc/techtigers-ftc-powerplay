package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Allows a servo to reach a final position in a set amount of time
 */
public class MotorAction implements IAction {
    private double duration;
    private final double targetPosition;
    private final double initialPosition;
    private final double INTERVAL = 0.025;
    private final double stepSize;
    private final String key;

    /**
     * Initializes values for servo action (Will default initial position to 0)
     *
     * @param targetPosition Target position of the servo
     * @param duration       Duration that the servo should rotate over in seconds
     */
    public MotorAction(double targetPosition, double duration, String key) {
        this(targetPosition, duration, 0, key);
    }

    /**
     * Initializes values for servo action
     *
     * @param targetPosition Target position of the servo
     * @param duration       Duration that the servo should rotate over in seconds
     * @param initialPosition Initial postition of the servo
     */
    public MotorAction(double targetPosition, double duration, double initialPosition, String key) {
        this.targetPosition = targetPosition;
        this.initialPosition = initialPosition;
        double actualDistance = targetPosition - this.initialPosition;
        this.duration = (INTERVAL * (int) (duration / INTERVAL));
        double stepSize = 0;
        if (this.duration == 0) {
            this.duration = duration;
        } else {
            stepSize = actualDistance / (this.duration / INTERVAL);
        }
        this.stepSize = Double.isNaN(stepSize)? 0: stepSize;
        this.key = key;
    }

    /**
     * Calculates the position of the servo at a given time
     *
     * @param time Current time in seconds
     * @param outputPowers The hashmap that the action sets powers in
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        double currentStep = Math.floor(time/ INTERVAL);

        double position;
        if (stepSize < 0) {
            position = Math.max(this.initialPosition + (currentStep * this.stepSize), targetPosition);
        } else {
            position = Math.min(this.initialPosition + (currentStep * this.stepSize), targetPosition);
        }
        if(key == "base"){
            System.out.println("Position " + position);
            System.out.println("Initial Pos " + initialPosition);
            System.out.println("current step " + currentStep);
            System.out.println("Step Size " + stepSize);
        }
        outputPowers.put(key, position);
    }

    /**
     * Returns duration for action in seconds
     *
     * @return The total duration of the action
     */
    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {
        outputPowers.put(key, targetPosition);
    }
}
