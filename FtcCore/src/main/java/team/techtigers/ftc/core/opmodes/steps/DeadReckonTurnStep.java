package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

/**
 * A dead reckon drive step (does not use sensors)
 */
public class DeadReckonTurnStep implements IStep {
    double time, turnPower;
    ElapsedTime currTime;

    /**
     * Initialize a DeadReckonDriveStep
     *
     * @param time      The required time
     * @param turnPower The power given to turn the robot
     */
    public DeadReckonTurnStep(double time, double turnPower) {
        this.time = time;
        this.turnPower = turnPower;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.TURN_POWER, 0);

        this.currTime = new ElapsedTime();
    }

    @Override
    public void update(State state) {
        if (currTime.seconds() >= time) {
            state.setValue(StateKeys.TURN_POWER, 0);
        } else {
            state.setValue(StateKeys.TURN_POWER, turnPower);
        }
    }

    @Override
    public boolean isFinished() {
        return this.currTime.seconds() >= this.time;
    }
}
