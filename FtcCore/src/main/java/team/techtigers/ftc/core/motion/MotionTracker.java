package team.techtigers.ftc.core.motion;

import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Will calculate the error of a linear motion from the robot compared to a given motion profile
 */
public class MotionTracker {
    private ElapsedTime elapsedTime;
    private MotionProfile profile;
    private double kp;
    private double ki;
    private double kd;

    /**
     * Initializes the basic values of the tracker
     *
     * @param profile The motion profile the tracker is tracking to.
     * @param kp      The proportional constant for the PID
     * @param ki      The integral constant for the PID
     * @param kd      The derivative constant for the PID
     */
    public MotionTracker(MotionProfile profile, double kp, double ki, double kd) {
        this.profile = profile;
        this.kp = kp;
        this.ki = ki;
        this.kd = kd;
    }

    /**
     * Resets the timer (Run when starting MotionProfile cycle)
     */
    public void init() {
        elapsedTime.reset();
    }

    /**
     * Runs PID calculations on the robot's position and the given position from the MotionProfile
     *
     * @param actualPosition The actual position of the robot
     * @return The power that should be given to a robot output
     */
    public double update(MotionState actualPosition) {
        // TODO: Implement this to compare target and actual and return a motor power through PIDs
        return 0.0;
    }
}
