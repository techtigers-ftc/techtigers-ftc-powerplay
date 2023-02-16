package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;
import org.tinylog.Logger;

/**
 * Class to move a certain distance in the X and/or Y directions using PIDs and Localization
 */
public class P2PDriveStep implements IStep {
    double initialTime, time, xTarget, yTarget, currTime, xStart, yStart;
    MotionProfile xProfile, yProfile;
    MotionTracker xTracker, yTracker;

    /**
     * Construct a P2PDriveStep robot centric
     * @param time The duration
     * @param xStart The starting x pos of the robot
     * @param xTarget The target x pos of the robot
     * @param yStart The starting y pos of the robot
     * @param yTarget The target y pos of the robot
     * @throws ProfileCalculationException Thrown when a calculation error happens in the IK profiles
     */
    public P2PDriveStep(double time, double xStart, double xTarget, double yStart, double yTarget) throws ProfileCalculationException {
        this.time = time;
        this.xStart = xStart;
        this.yStart = yStart;
        this.xTarget = xTarget;
        this.yTarget = yTarget;
        this.xProfile = MotionProfileBuilder.build(xTarget-xStart, time, 80, 500);
        this.yProfile = MotionProfileBuilder.build(yTarget-yStart, time, 80, 100);
        this.xTracker = new MotionTracker(xProfile, 0.02, 0.000003, 0);
        this.yTracker = new MotionTracker(yProfile, 0.2, 0.0000003, 0);

        this.currTime = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);
        state.setValue(StateKeys.ROBOT_HEADING, 0);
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

                double xPower = -this.xTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_X)-xStart));
                double yPower = -this.yTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_Y)-yStart));

                System.out.println("X: " + state.getValue(StateKeys.ROBOT_X) + ", " + xPower + ", " + this.xProfile.getMotionState(currTime-initialTime).position);
                System.out.println("Y: " + state.getValue(StateKeys.ROBOT_Y) + ", " + yPower + ", " + this.yProfile.getMotionState(currTime-initialTime).position);

                state.setValue(StateKeys.DRIVE_POWER_X, xPower);
                state.setValue(StateKeys.DRIVE_POWER_Y, yPower);

            } else {
                state.setValue(StateKeys.DRIVE_POWER_X, 0);
                state.setValue(StateKeys.DRIVE_POWER_Y, 0);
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