package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.cv.ConePositions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;

/**
 * Step that runs a different serial step based on the parking spot
 */
public class RightParkingStep implements IStep {
    private final StateKeys key;
    private IStep step;

    /**
     * Initializes the parking step
     *
     * @param key The Statekey to check for the parking position
     */
    public RightParkingStep(StateKeys key) {
        this.key = key;
        this.step = null;
    }

    /**
     * Returns the Serial Step containing the parking movement for the robot
     *
     * @param pos The parking position
     * @return A Serial Step for the parking movement
     */
    private IStep getParkingMovement(int pos) throws ProfileCalculationException, StatePropertyNotFoundException {
        switch (pos) {
            case ConePositions.CONE_LEFT:
                return new P2PDriveStep(1, 8);
            case ConePositions.CONE_MIDDLE:
                return new P2PDriveStep(1, 9);
            case ConePositions.CONE_RIGHT:
                return new P2PDriveStep(1, 10);
            default:
                return new P2PDriveStep(1, 9);
        }
    }

    @Override
    public void init(State state) {
        try {
            step = getParkingMovement((int) state.getValue(key));
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        step.init(state);
    }

    @Override
    public void update(State state) {
        step.update(state);
    }

    @Override
    public boolean isFinished() {
        return step.isFinished();
    }
}
