package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Allows a continuous servo to move for a certain time at a given power
 */
public class ContinuousServoAction implements IAction {
    private final double power;
    private final double duration;
    private final String servoName;

    /**
     * Initializes values for the continuous servo action
     *
     * @param power    The power the servo will run at
     * @param duration Duration that the servo will run
     */
    public ContinuousServoAction(double power, double duration, String servoName) {
        this.power = power;
        this.duration = duration;
        this.servoName = servoName;
    }


    /**
     * Calculates the position of the servo at a given time
     *
     * @param time         Current time in seconds
     * @param outputPowers The hashmap that the action sets powers in
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        if (time < duration) {
            return;
        }

        outputPowers.put(servoName, power);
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
        return;
    }
}
