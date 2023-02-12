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

/**
 * Class to move a certain distance in the X and/or Y directions using PIDs and Localization
 */
public class P2PDriveStep implements IStep {
    double initialTime, time, xDelta, yDelta, currTime;
    MotionProfile xProfile, yProfile;
    MotionTracker xTracker, yTracker;

    /**
     * Construct a P2PDriveStep robotcentric
     * @param time The duration
     * @param xDelta The change in X position
     * @param yDelta The change in Y position
     * @throws InvalidMotionProfileCalculationException
     */
    public P2PDriveStep(double time, double xDelta, double yDelta) throws InvalidMotionProfileCalculationException {
        this.time = time;
        this.xDelta = xDelta;
        this.yDelta = yDelta;
        this.xProfile = MotionProfileBuilder.build(xDelta, time, 20, 10);
        this.yProfile = MotionProfileBuilder.build(yDelta, time, 20, 10);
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

                // Switching X and Y to account for reversed directions in localization
                System.out.println("X Error");
                double xPower = this.xTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_Y)));
                System.out.println("Y Error");
                double yPower = this.yTracker.calculateOutput(new MotionState(0, 0, state.getValue(StateKeys.ROBOT_X)));

                state.setValue(StateKeys.DRIVE_POWER_X, xPower/80 * 2*Math.sqrt(2));
                state.setValue(StateKeys.DRIVE_POWER_Y, -yPower/80);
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
        Logger.tag("telemetry").debug("time:" + String.valueOf(time));
        Logger.tag("telemetry").debug("Predicted x power:" + String.valueOf(this.xProfile.getMotionState(time).velocity));
        Logger.tag("telemetry").debug("Predicted y power:" + String.valueOf(this.yProfile.getMotionState(time).velocity));
    }

    @Override
    public boolean isFinished() {
        return this.currTime > (this.initialTime + this.time);
    }
}
