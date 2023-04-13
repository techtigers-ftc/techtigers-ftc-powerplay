package org.firstinspires.ftc.teamcode.actions;

import java.util.HashMap;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.IAction;

public class ClawConeDetectionAction implements IAction {
    private double distance;
    private double duration = Double.POSITIVE_INFINITY;
    private final double CLOSED_CLAW_DISTANCE = 5.0;

    /**
     * Updates the output powers of the servos
     *
     * @param time         Current time
     * @param outputPowers
     */
    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {


        try {

            if (State.getInstance().getValue(StateKeys.ARE_CONES_INTACT) == 0) {
                duration = time;
                return;
            }
            double dist = State.getInstance().getValue(StateKeys.DISTANCE_SENSOR);
            if (dist < CLOSED_CLAW_DISTANCE) {
                double curr = State.getInstance().getValue(StateKeys.CONES_LEFT);
                State.getInstance().setValue(StateKeys.CONES_LEFT, curr - 1);
            }
            duration = time;
            return;
        } catch (StatePropertyNotFoundException e) {
            new RuntimeException(e.getMessage());
        }
    }

    /**
     * Returns the duration that the action will run for
     *
     * @return Duration
     */
    @Override
    public double getDuration() {
        return duration;
    }

    /**
     * Sets the final position of the action
     *
     * @param outputPowers
     */
    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {

    }
}