package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Allows a servo to reach a final position in a set amount of time
 */
public class ServoAction implements IServoAction {
    private double duration;
    private boolean ended = false;
    private double targetPosition;
    private final double initialPosition;
    private final double INTERVAL = 25;
    private double linkSize;
    private double threshold;
    private String key;


    /**
     * Initializes values for servo action (Will default initial position to 0)
     *
     * @param targetPosition Target position of the servo
     * @param duration       Duration that the servo should rotate over
     */
    public ServoAction(double targetPosition, double duration, double threshold, String key) {
        this(targetPosition, duration, 0, threshold, key);
    }

    /**
     * Initializes values for servo action
     *
     * @param targetPosition Target position of the servo
     * @param duration       Duration that the servo should rotate over
     * @param initialPosition Initial position of the servo
     */
    public ServoAction(double targetPosition, double duration, double initialPosition, double threshold, String key) {
        this.targetPosition = targetPosition;
        this.duration = (int) (INTERVAL * (int) (duration / INTERVAL));
        this.initialPosition = initialPosition;
        double actualDistance = targetPosition - this.initialPosition;
        this.linkSize = actualDistance / (this.duration / INTERVAL);
        this.key = key;
        this.threshold = threshold;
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
        // probably change this later to use motion profiles
        this.ended = Math.abs(position - this.targetPosition) < threshold;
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

    @Override
    public boolean ended() {
        return this.ended;
    }
}
