package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.cv.ConePositions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonTurnStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

/**
 * Step that runs a different serial step based on the parking spot
 */
public class ParkingStep implements IStep {
    private final StateKeys key;
    private IStep step;
    private final String config;

    /**
     * Initializes the parking step
     * @param key The Statekey to check for the parking position
     * @param config Which side of the field the robot is on. Either left or right
     */
    public ParkingStep(StateKeys key, String config) {
        this.key = key;
        this.step = null;
        this.config = config;
    }

    /**
     * Returns the Serial Step containing the parking movement for the robot
     * @param pos The parking position
     * @return A Serial Step for the parking movement
     */
    private IStep getParkingMovement(int pos) {
        double forwardVelocity = -0.3;
        double adjustAngle = Math.toRadians(7);
        double turnMultiplier = config.equals("right")? 1: -1;

        double yForward = forwardVelocity * Math.cos(adjustAngle);
        double xForward = forwardVelocity * Math.sin(adjustAngle);

        switch (pos) {
            case ConePositions.CONE_LEFT:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(3350, xForward, yForward),
                        new DeadReckonDriveStep(700, xForward, -yForward),
                        new DeadReckonTurnStep(1100, 0.5 * turnMultiplier),
                        new DeadReckonDriveStep(3000, xForward,
                                turnMultiplier * yForward),
                });
            case ConePositions.CONE_MIDDLE:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(2750, xForward, yForward),
                });
            case ConePositions.CONE_RIGHT:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(3350, xForward, yForward),
                        new DeadReckonDriveStep(600, xForward, -yForward),
                        new DeadReckonTurnStep(1100, 0.5 * turnMultiplier),
                        new DeadReckonDriveStep(2000 + (turnMultiplier) * 200, xForward,
                                turnMultiplier * -yForward),
                });
            default:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(2750, xForward, yForward),
                });
        }
    }

    @Override
    public void init(State state) {
        try {
            step = getParkingMovement((int) state.getValue(key));
        } catch (StatePropertyNotFoundException e) {
            throw new IllegalArgumentException("Key is not set in ParkingStep");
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
