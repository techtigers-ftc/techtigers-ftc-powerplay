package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Allows a servo to reach a final position in a set amount of time
 */
public class SlideAction implements IAction {
    private final double duration;
    private final double targetPosition;
    private final double initialPosition;
    private final String powerKey;
    private final String positionKey;

    /**
     * Initializes values for servo action
     *
     * @param targetPosition  Target position of the servo
     * @param duration        Duration that the servo should rotate over in seconds
     * @param initialPosition Initial postition of the servo
     */
    public SlideAction(double targetPosition, double duration, double initialPosition, String powerKey, String positionKey) {
        this.targetPosition = targetPosition;
        this.initialPosition = initialPosition;
        this.duration = duration;
        this.positionKey = positionKey;
        this.powerKey = powerKey;
    }

    /**
     * Calculates the position of the servo at a given time
     *
     * @param time         Current time in seconds
     * @param outputPowers The hashmap that the action sets powers in
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        outputPowers.put(positionKey, targetPosition);
        if (initialPosition > targetPosition) {
            outputPowers.put(powerKey, 0.85);
        } else {
            outputPowers.put(powerKey, 1.0);
        }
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
        outputPowers.put(positionKey, targetPosition);
    }
}
