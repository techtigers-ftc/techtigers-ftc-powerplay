package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;

/**
 * Class to move a certain distance in the X and/or Y directions using PIDs and Localization
 */
public class P2PDriveStep implements IStep {
    double duration, counter;
    int driveIndex;
    ElapsedTime timer;

    /**
     * Construct a P2PDriveStep robot centric
     *
     * @param duration   The duration
     * @param driveIndex The index of the desired drive used in the Drive Factory
     * @throws ProfileCalculationException Thrown when a calculation error happens in the IK profiles
     */
    public P2PDriveStep(double duration, int driveIndex) throws ProfileCalculationException {
        this.duration = duration;
        this.driveIndex = driveIndex;
        this.counter = 0;
        this.timer = new ElapsedTime();
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.START_P2P_DRIVE, 0);
        timer.reset();
    }

    @Override
    public void update(State state) {
        if (counter == 0) {
            state.setValue(StateKeys.START_P2P_DRIVE, driveIndex);
            counter++;
        } else {
            state.setValue(StateKeys.START_P2P_DRIVE, 0);
        }
    }

    @Override
    public boolean isFinished() {
        return timer.seconds() > duration;
    }
}