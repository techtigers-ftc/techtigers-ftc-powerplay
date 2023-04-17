package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.cv.ConePositions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;

/**
 * Step that runs a different serial step based on the parking spot
 */
public class TurnAdjustStep implements IStep {
    private boolean isFinished;
    private IStep step;
    private boolean isRight;

    public TurnAdjustStep(boolean isRight) {
        this.step = null;
        this.isFinished = false;
        this.isRight = isRight;
    }

    @Override
    public void init(State state) {
        try {
            if (state.getValue(StateKeys.ARE_CONES_INTACT) == 0) {
                if (isRight) {
                    step = new P2PDriveStep(1.25, 4);
                } else {
                    step = new P2PDriveStep(1.25, 2);
                }
                step.init(state);
                state.setValue(StateKeys.ARE_CONES_INTACT, 1);
            } else {
                isFinished = true;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    @Override
    public void update(State state) {
        if (!isFinished) {
            step.update(state);
            if (step.isFinished()) {
                isFinished = true;
            }
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
