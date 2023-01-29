package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;

public class P2PDriveStep implements IStep {
    double initialTime, time, xDelta, yDelta, thetaDelta, currTime;
    MotionProfile xProfile, yProfile, thetaProfile;
    MotionTracker xTracker, yTracker, thetaTracker;

    public P2PDriveStep(double time, double xDelta, double yDelta, double thetaDelta) throws InvalidMotionProfileCalculationException {
        this.time = time;
        this.xDelta = xDelta;
        this.yDelta = yDelta;
        this.thetaDelta = thetaDelta;
        this.thetaProfile = MotionProfileBuilder.build(thetaDelta, time, 100, 10);
        this.xProfile = MotionProfileBuilder.build(xDelta, time, 100, 10);
        this.yProfile = MotionProfileBuilder.build(xDelta, time, 100, 10);
        this.xTracker = new MotionTracker(xProfile, 1, 1, 1);
        this.yTracker = new MotionTracker(yProfile, 1, 1, 1);
        this.thetaTracker = new MotionTracker(xProfile, 1, 1, 1);
        this.currTime = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.ROBOT_HEADING, 0);
//        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        try {
            this.initialTime = state.getValue(StateKeys.TIME);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(State state) {
        try {
            this.currTime = state.getValue(StateKeys.TIME);
            if (this.currTime < (this.initialTime + this.time)) {
                double turnPower = this.thetaTracker.calculateOutput(new MotionState(state.getValue(StateKeys.ROBOT_HEADING), 0, 0));
                state.setValue(StateKeys.TURN_POWER, turnPower);
                double xPower = this.xTracker.calculateOutput(new MotionState(0, state.getValue(StateKeys.ROBOT_ACCELERATION_X), state.getValue(StateKeys.ROBOT_X)));
                double yPower = this.xTracker.calculateOutput(new MotionState(0, state.getValue(StateKeys.ROBOT_ACCELERATION_Y), state.getValue(StateKeys.ROBOT_Y)));
                double totalPower = Math.sqrt(Math.pow(xPower, 2) + Math.pow(yPower, 2));
                double heading = state.getValue(StateKeys.ROBOT_HEADING);
                state.setValue(StateKeys.DRIVE_POWER_X, totalPower * Math.cos(heading));
                state.setValue(StateKeys.DRIVE_POWER_Y, totalPower * Math.sin(heading));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean isFinished() {
        return this.currTime < (this.initialTime + this.time);
    }
}
