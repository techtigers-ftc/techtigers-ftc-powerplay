package org.firstinspires.ftc.teamcode.actions;

import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import java.util.HashMap;

import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.utils.Pid;

/**
 * Moves slides to a point a certain distance away from something
 */
public class DistanceAction implements IAction {
    private double duration;
    private final double targetDistance;
    private final double initialPosition;
    private final String key;
    private DistanceSensor sensor;
    private int counter;
    private Pid pid;

    /**
     * Initializes values for the distance action
     *
     * @param targetDistance  Target distance for the sensor
     * @param initialDistance Initial distance of the sensor
     * @param sensor The distance sensor
     * @param key The key of the slides
     */
    public DistanceAction(double targetDistance, double initialDistance, DistanceSensor sensor, String key) {
        this.targetDistance = targetDistance;
        this.initialPosition = initialDistance / SlideConstants.HORIZONTAL_CM_PER_TICK;
        this.key = key;
        this.sensor = sensor;
        this.counter = 0;
        this.pid = new Pid(SlideConstants.HORIZONTAL_CM_PER_TICK, 0, 0);
        this.duration = Double.POSITIVE_INFINITY;
    }

    /**
     * Calculates the position of the servo at a given time
     *
     * @param time         Current time in seconds
     * @param outputPowers The hashmap that the action sets powers in
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        if (counter == 0) {
            pid.reset();
            counter++;
        }
        double error = targetDistance - sensor.getDistance(DistanceUnit.CM);

        if (Math.abs(error) < 2) {
            duration = time;
            return;
        }
        double targetPosition = pid.calculateOutput(error) + initialPosition;
        outputPowers.put(key, targetPosition);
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
        outputPowers.put(key, targetDistance / SlideConstants.HORIZONTAL_CM_PER_TICK);
    }
}
