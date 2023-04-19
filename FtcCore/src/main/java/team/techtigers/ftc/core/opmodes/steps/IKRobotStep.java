package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

/**
 * Executes an Inverse Kinematics profile using robot centric coordinates
 */
public class IKRobotStep implements IStep{
    private final ElapsedTime currTime;
    private boolean isFinished;
    private final double x;
    private final double y;
    private final double height;
    private final double duration;
    private final int profile;
    private double counter;

    public IKRobotStep(double x, double y, double height, double duration) {
        this(x, y, height, duration, 1);
    }

    /**
     * Initializes the IKStep
     * @param x The targeted x-coordinate
     * @param y The targeted x-coordinate
     * @param height The targeted height
     * @param duration THe duration of the profile
     */
    public IKRobotStep(double x, double y, double height, double duration, int profile){
        this.x = x;
        this.y = y;
        this.height = height;
        this.duration = duration;
        this.profile = profile;
        counter = 0;
        currTime = new ElapsedTime();
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_POS_X, x);
        state.setValue(StateKeys.ARM_POS_Y, y);
        state.setValue(StateKeys.ARM_POS_Z, height);
        state.setValue(StateKeys.START_ROBOT_IK_PROFILE, profile);
        this.isFinished = false;
        currTime.reset();
    }

    @Override
    public void update(State state) {
        System.out.println("IK ROBOT STEP");
        if (counter > 0) {
            state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 0);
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
