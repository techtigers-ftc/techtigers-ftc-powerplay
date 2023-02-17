package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.utils.Pid;

import org.tinylog.Logger;

/**
 * Class to move a certain distance in the X and/or Y directions using PIDs and Localization
 */
public class P2PDriveStep implements IStep {
    double initialTime, time, currTime;
    MotionProfile xProfile, yProfile;
    MotionTracker xTracker, yTracker;
    Pose2D start, target;
    Pid headingPid;

    /**
     * Construct a P2PDriveStep robot centric
     * @param time The duration
     * @param start The starting position of the robot
     * @param target The target position of the robot
     * @param pids The pids for the motion profiles. An array with x first, then y, then heading
     * @throws ProfileCalculationException Thrown when a calculation error happens in the IK profiles
     */
    public P2PDriveStep(double time, Pose2D start, Pose2D target, Pid[] pids) throws ProfileCalculationException {
        this.time = time;
        this.start = start;
        this.target = target;
        this.xProfile = MotionProfileBuilder.build(target.x-start.x, time, 80, 500);
        this.yProfile = MotionProfileBuilder.build(target.y-start.y, time, 80, 500);
        this.xTracker = new MotionTracker(xProfile, pids[0]);
        this.yTracker = new MotionTracker(yProfile, pids[1]);
        this.headingPid = pids[2];

        this.currTime = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);
        xTracker.init();
        yTracker.init();
        try {
            this.initialTime = state.getValue(StateKeys.TIME);
        } catch (Exception e) {
            throw new RuntimeException("Time Problem: " + e.getMessage());
        }
    }

    @Override
    public void update(State state) {
        try {

            System.out.println();

            this.currTime = state.getValue(StateKeys.TIME);
            if (this.currTime < (this.initialTime + this.time)) {

                double xPower = -this.xTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_X)-start.x));
                double yPower = -this.yTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_Y)-start.y));
                double turnPower = this.headingPid.calculateOutput(target.orientation - state.getValue(StateKeys.ROBOT_HEADING));

                state.setValue(StateKeys.DRIVE_POWER_X, xPower);
                state.setValue(StateKeys.DRIVE_POWER_Y, yPower);
                state.setValue(StateKeys.TURN_POWER, turnPower);

            } else {
                state.setValue(StateKeys.DRIVE_POWER_X, 0);
                state.setValue(StateKeys.DRIVE_POWER_Y, 0);
                state.setValue(StateKeys.TURN_POWER, 0);
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * Method for debug purposes
     * @param time Some given time
     */
    void getPredictedVelocity(double time) {
        Logger.tag("telemetry").debug("time:" + time);
        Logger.tag("telemetry").debug("Predicted x power:" + this.xProfile.getMotionState(time).velocity);
        Logger.tag("telemetry").debug("Predicted y power:" + this.yProfile.getMotionState(time).velocity);
    }

    @Override
    public boolean isFinished() {
        return this.currTime > (this.initialTime + this.time);
    }
}