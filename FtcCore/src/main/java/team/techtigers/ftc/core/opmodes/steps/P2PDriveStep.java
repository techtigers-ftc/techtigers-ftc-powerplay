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
        this.thetaProfile = MotionProfileBuilder.build(thetaDelta, time, 20, 100);
        this.xProfile = MotionProfileBuilder.build(xDelta, time, 20, 10);
        this.yProfile = MotionProfileBuilder.build(yDelta, time, 20, 10);
        this.thetaTracker = new MotionTracker(thetaProfile, 1, 0, 0);
        this.xTracker = new MotionTracker(xProfile, 1, 0.001, 1500);
        this.yTracker = new MotionTracker(yProfile, 0.8, 0.001, 1500);

        this.currTime = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);
        state.setValue(StateKeys.ROBOT_HEADING, 0);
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
                System.out.println("Turn Error");
                double turnPower = this.thetaTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_HEADING)));

                // Switching X and Y to account for reversed directions in localization
                System.out.println("X Error");
                double xPower = this.xTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_Y)));
                System.out.println("Y Error");
                double yPower = this.yTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_X)));

                state.setValue(StateKeys.TURN_POWER, turnPower/10);
//                state.setValue(StateKeys.DRIVE_POWER_X, xPower/80 * 2*Math.sqrt(2));
//                state.setValue(StateKeys.DRIVE_POWER_Y, -yPower/80);
            } else {
//                state.setValue(StateKeys.DRIVE_POWER_X, 0);
//                state.setValue(StateKeys.DRIVE_POWER_Y, 0);
                state.setValue(StateKeys.TURN_POWER, 0);
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    void getPredictedVelocity(double time) {
        Logger.tag("telemetry").debug("time:" + String.valueOf(time));
        Logger.tag("telemetry").debug("Predicted x power:" + String.valueOf(this.xProfile.getMotionState(time).velocity));
        Logger.tag("telemetry").debug("Predicted y power:" + String.valueOf(this.yProfile.getMotionState(time).velocity));
    }

    @Override
    public boolean isFinished() {
        return this.currTime > (this.initialTime + this.time);
    }
}
