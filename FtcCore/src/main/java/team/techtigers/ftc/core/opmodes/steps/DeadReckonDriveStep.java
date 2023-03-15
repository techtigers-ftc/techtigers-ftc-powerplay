package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

/**
 * A dead reckon drive step (does not use sensors)
 */
public class DeadReckonDriveStep implements IStep {
    double time, xVel, yVel;
    ElapsedTime currTime;

    /**
     * Initialize a DeadReckonDriveStep
     *
     * @param time The required time
     * @param xVel The required X velocity
     * @param yVel The required Y velocity
     */
    public DeadReckonDriveStep(double time, double xVel, double yVel) {
        this.time = time;
        this.xVel = xVel;
        this.yVel = yVel;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        this.currTime = new ElapsedTime();
    }

    @Override
    public void update(State state) {
        if (this.isFinished()) {
            state.setValue(StateKeys.DRIVE_POWER_X, 0);
            state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        } else {
            state.setValue(StateKeys.DRIVE_POWER_X, this.xVel);
            state.setValue(StateKeys.DRIVE_POWER_Y, this.yVel);
        }
        System.out.println("Drive Finished: " + this.isFinished());
    }

    @Override
    public boolean isFinished() {
        return this.currTime.seconds() >= this.time;
    }
}
