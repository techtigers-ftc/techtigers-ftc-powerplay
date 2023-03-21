package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.cv.ConePositions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.utils.Pid;

/**
 * Step that runs a different serial step based on the parking spot
 */
public class ParkingStep implements IStep {
    private final StateKeys key;
    private IStep step;

    /**
     * Initializes the parking step
     *
     * @param key The Statekey to check for the parking position
     */
    public ParkingStep(StateKeys key) {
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
                return new ParallelStep(new IStep[]{
                        new IKRobotStep(0, 0, 0, 1),
                        new P2PDriveStep(1.25, 4)
                });
            case ConePositions.CONE_MIDDLE:
                return new SerialStep(new IStep[]{
                        new ParallelStep(new IStep[]{
                                new IKRobotStep(0, 0, 0, 1),
                                new P2PDriveStep(1.25, 5)
                        })
                });
            case ConePositions.CONE_RIGHT:
                return new SerialStep(new IStep[]{
                        new ParallelStep(new IStep[]{
                                new IKRobotStep(0, 0, 0, 1),
                                new P2PDriveStep(1.25, 6)
                        })
                });
            default:
                return new SerialStep(new IStep[]{
                        new ParallelStep(new IStep[]{
                                new IKRobotStep(0, 0, 0, 1),
                                new P2PDriveStep(1.25, 5)
                        })
                });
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
