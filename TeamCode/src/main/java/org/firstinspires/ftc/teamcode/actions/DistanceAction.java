package org.firstinspires.ftc.teamcode.actions;

import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import java.util.HashMap;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.opmodes.steps.IStep;

public class DistanceAction implements IAction {
    private double distance;
    private String key;
    private double duration;
    private double initialPosition;

    public DistanceAction(double distance, double intitialPosition, String key) {
        this.distance = distance;
        this.key = key;
        this.duration = Double.POSITIVE_INFINITY;
        this.initialPosition = intitialPosition;
    }

    @Override
    public void update(double time, HashMap<String, Double> outputPowers) {
        State state = State.getInstance();

        if (outputPowers.get(key) == null) {
            outputPowers.put(key, initialPosition);
        }
        try {
            if (state.getValue(StateKeys.DISTANCE_SENSOR) <= distance
                    || outputPowers.get(key) > SlideConstants.HORIZONTAL_SLIDE_MAX_TICKS) {
                duration = time;
                return;
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        outputPowers.put(key, outputPowers.get(key) + 15);
    }

    @Override
    public double getDuration() {
        return duration;
    }

    @Override
    public void setFinalPosition(HashMap<String, Double> outputPowers) {}
}