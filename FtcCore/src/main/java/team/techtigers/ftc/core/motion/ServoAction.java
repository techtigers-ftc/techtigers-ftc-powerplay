package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Allows a servo to reach a final position in a set amount of time
 */
public class ServoAction implements IServoAction {
    private double duration;
    private double targetPosition;
    private final double initialPosition;
    private final double INTERVAL = 25;
    private double linkSize;
    private String key;

    /**
     * Initializes values for servo action (Will default initial position to 0)
     *
     * @param targetPosition Target position of the servo
     * @param duration       Duration that the servo should rotate over
     */
    public ServoAction(double targetPosition, double duration, String key) {
        this(targetPosition, duration, 0, key);
    }

    /**
     * Initializes values for servo action
     *
     * @param targetPosition Target position of the servo
     * @param duration       Duration that the servo should rotate over
     * @param initialPosition Initial postition of the servo
     */
    public ServoAction(double targetPosition, double duration, double initialPosition, String key) {
        this.targetPosition = targetPosition;
        this.duration = (int) (INTERVAL * (int) (duration / INTERVAL));
        this.initialPosition = initialPosition;
        double actualDistance = targetPosition - this.initialPosition;
        this.linkSize = actualDistance / (this.duration / INTERVAL);
        this.key = key;

    }

    /**
     * Calculates the position of the servo at a given time
     *
     * @param time current time
     * @return Servo Position
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        double currentLink = Math.floor(time/ INTERVAL);
        double position = Math.min(this.initialPosition + (currentLink * this.linkSize), targetPosition);
        outputPowers.put(key, position);
    }

    /**
     * Returns duration
     *
     * @return If the servo is finished
     */
    @Override
    public double getDuration() {
        return duration;
    }
}
