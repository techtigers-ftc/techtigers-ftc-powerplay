package team.techtigers.ftc.core.motion;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.utils.Pid;

/**
 * Will calculate the error of a linear motion from the robot compared to a given motion profile
 */
public class MotionTracker {
    private final ElapsedTime runTime;
    private final MotionProfile profile;
    private final Pid pid;

    /**
     * Initializes the basic values of the tracker
     *
     * @param profile The motion profile the tracker is tracking to.
     * @param kp      The proportional constant for the PID
     * @param ki      The integral constant for the PID
     * @param kd      The derivative constant for the PID
     */
    public MotionTracker(MotionProfile profile, double kp, double ki, double kd) {
        this.runTime = new ElapsedTime();
        this.profile = profile;
        this.pid = new Pid(kp, ki, kd);
    }

    /**
     * Overload constructor to take a pid object instead of values
     *
     * @param profile The motion profile for the tracker
     * @param pid     The Pid object
     */
    public MotionTracker(MotionProfile profile, Pid pid) {
        this.runTime = new ElapsedTime();
        this.profile = profile;
        this.pid = pid;
    }

    /**
     * Resets the timer (Run when starting MotionProfile cycle)
     */
    public void init() {
        runTime.reset();
        pid.reset();
    }

    /**
     * Returns if the tracker has reached the profile duration
     *
     * @return True if tracking is complete, false otherwise
     */
    public boolean isFinished() {
        return runTime.seconds() > profile.duration;
    }

    /**
     * Runs PID calculations on the robot's position and the given position from the MotionProfile
     *
     * @param actualPose The actual position of the robot
     * @return The power that should be given to a robot output
     */
    public double calculateOutput(MotionState actualPose) {
        double error = this.profile.getMotionState(runTime.seconds()).position - actualPose.position;
        return this.pid.calculateOutput(error, actualPose.velocity);
    }
}
