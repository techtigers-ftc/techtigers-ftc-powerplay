package org.firstinspires.ftc.teamcode.subprocesses;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionTracker;

public class SlideCalculator {
    private MotionProfile profile;
    private MotionTracker tracker;

    private final double KP = 1;
    private final double KI = 1;
    private final double KD = 1;

    public SlideCalculator() {
       profile = null;
       tracker = null;
    }

    /**
     * Resets motion profiles for slide movement
     */
    public void reset(double distance, double duration, double maxVelocity, double maxAcceleration,
                      double jerk) {
        MotionProfileBuilder builder = new MotionProfileBuilder(distance, duration, maxVelocity,
                maxAcceleration, jerk);
        builder.init();
        this.profile = builder.build();

        this.tracker = new MotionTracker(this.profile, KP, KI, KD);
        this.tracker.init();
    }

    /**
     * Performs the subprocess' task every cycle
     */
    void process(State state) {
//        this.tracker.calculateOutput(state.getValue())
    }
}
