package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.logging.TelemetryWriter;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;
import org.tinylog.Logger;

public class P2PDriveStep implements IStep {
    double initialTime, time, xDelta, yDelta, thetaDelta, currTime;
    MotionProfile xProfile, yProfile, thetaProfile;
    MotionTracker xTracker, yTracker, thetaTracker;



    public P2PDriveStep(double time, double xDelta, double yDelta, double thetaDelta) throws InvalidMotionProfileCalculationException {
        this.time = time;
        this.xDelta = xDelta;
        this.yDelta = yDelta;
        this.thetaDelta = thetaDelta;
        this.thetaProfile = MotionProfileBuilder.build(thetaDelta, time, 80, 100);
        this.xProfile = MotionProfileBuilder.build(xDelta, time, 80, 100);
        this.yProfile = MotionProfileBuilder.build(yDelta, time, 80, 100);
        this.xTracker = new MotionTracker(xProfile, 0, 0, 0);
        this.yTracker = new MotionTracker(yProfile, 0, 0, 0);
        this.thetaTracker = new MotionTracker(thetaProfile, 0, 0, 0);
        this.currTime = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);
        state.setValue(StateKeys.ROBOT_HEADING, 0);
//        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        try {
            this.initialTime = state.getValue(StateKeys.TIME);
        } catch (Exception e) {
            throw new RuntimeException("Time Problem: " + e.getMessage());
        }
    }

    @Override
    public void update(State state) {
        try {
            this.currTime = state.getValue(StateKeys.TIME);
            if (this.currTime < (this.initialTime + this.time)) {
                double turnPower = this.thetaTracker.calculateOutput(new MotionState(state.getValue(StateKeys.ROBOT_HEADING), 0, 0));
                state.setValue(StateKeys.TURN_POWER, turnPower/80);
                double xPower = this.xTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_X)));
                double yPower = this.yTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_Y)));
                double totalPower = Math.sqrt(Math.pow(xPower, 2) + Math.pow(yPower, 2));
//                double heading = state.getValue(StateKeys.ROBOT_HEADING);
                double heading = 0;
                state.setValue(StateKeys.DRIVE_POWER_X, totalPower * Math.sin(heading)/80);
                state.setValue(StateKeys.DRIVE_POWER_Y, -totalPower * Math.cos(heading)/80);
                this.getPredictedVelocity(this.currTime);
            } else {
                state.setValue(StateKeys.DRIVE_POWER_X, 0);
                state.setValue(StateKeys.DRIVE_POWER_Y, 0);
                state.setValue(StateKeys.TURN_POWER, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void getPredictedVelocity(double time) {
        Logger.tag("telemetry").debug("time:" + String.valueOf(time));
        Logger.tag("telemetry").debug("Predicted x power:" + String.valueOf(this.xProfile.getMotionState(time).velocity));
        Logger.tag("telemetry").debug("Predicted y power:" + String.valueOf(this.yProfile.getMotionState(time).velocity));
        System.out.println("time:" + String.valueOf(time));
        System.out.println("Predicted x power:" + String.valueOf(this.xProfile.getMotionState(time).velocity));
        System.out.println("Predicted y power:" + String.valueOf(this.yProfile.getMotionState(time).velocity));
    }

    @Override
    public boolean isFinished() {
        return this.currTime > (this.initialTime + this.time);
    }
}
