package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.cv.ConePositions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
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
    private IStep getParkingMovement(int pos, State state) throws ProfileCalculationException, StatePropertyNotFoundException {
        Pid[] SHORT_Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.1, 0, 0), new Pid(-0.2, 0, 0)};
        Pid[] LONG_Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.7, 2, 0), new Pid(-0.2, 0, 0)};

        double robotX = state.getValue(StateKeys.ROBOT_X);
        double robotY = state.getValue(StateKeys.ROBOT_Y);

        switch (pos) {
            case ConePositions.CONE_LEFT:
                return new ParallelStep(new IStep[] {
                        new IKRobotStep(0, 0, 0, 1),
                        new P2PDriveStep(1.25, new Pose2D(124, 24, 0), new Pose2D(124, 65, 0), SHORT_Y_PID)
                });
            case ConePositions.CONE_MIDDLE:
                return new SerialStep(new IStep[]{
                        new ParallelStep(new IStep[] {
                                new IKRobotStep(0, 0, 0, 1),
                                new P2PDriveStep(1.25, new Pose2D(124, 24, 0), new Pose2D(124, 0, 0), SHORT_Y_PID)
                        })
                });
            case ConePositions.CONE_RIGHT:
                return new SerialStep(new IStep[]{
                        new ParallelStep(new IStep[] {
                                new IKRobotStep(0, 0, 0, 1),
                                new P2PDriveStep(1.25, new Pose2D(124, 24, 0), new Pose2D(124, -60, 0), LONG_Y_PID)
                        })
                });
            default:
                return new SerialStep(new IStep[]{
                        new ParallelStep(new IStep[] {
                                new IKRobotStep(0, 0, 0, 1),
                                new P2PDriveStep(1.25, new Pose2D(124, 24, 0), new Pose2D(124, 0, 0), SHORT_Y_PID)
                        })
                });
        }
    }

    @Override
    public void init(State state) {
        try {
            step = getParkingMovement((int) state.getValue(key), state);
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
