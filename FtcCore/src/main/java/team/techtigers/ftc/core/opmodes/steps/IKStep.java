package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

/**
 * Executes an Inverse Kinematics profile using robot centric coordinates
 */
public class IKStep implements IStep{
    private final ElapsedTime currTime;
    private boolean isFinished;
    private final double x;
    private final double y;
    private final double height;
    private final double duration;
    private double counter;

    /**
     * Initializes the IKStep
     * @param x The targeted x-coordinate
     * @param y The targeted x-coordinate
     * @param height The targeted height
     * @param duration THe duration of the profile
     */
    public IKStep(double x, double y, double height, double duration){
        this.x = x;
        this.y = y;
        this.height = height;
        this.duration = duration;
        counter = 0;
        currTime = new ElapsedTime();
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_CLAW, 0);
        state.setValue(StateKeys.ARM_POS_X, x);
        state.setValue(StateKeys.ARM_POS_Y, y);
        state.setValue(StateKeys.ARM_POS_Z, height);
        state.setValue(StateKeys.START_IK_PROFILE, 1);
        this.isFinished = false;
        currTime.reset();
    }

    @Override
    public void update(State state) {
        if (counter > 0) {
            state.setValue(StateKeys.START_IK_PROFILE, 0);
        }
        if (currTime.seconds() > duration){
            this.isFinished = true;
        }
        counter++;
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
