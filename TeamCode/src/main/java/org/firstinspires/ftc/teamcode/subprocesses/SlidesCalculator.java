package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.Instructions;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;
import team.techtigers.ftc.core.motion.MotionState;
import team.techtigers.ftc.core.motion.MotionTracker;

public class SlidesCalculator {
    private MotionProfile profile;
    private MotionTracker tracker;

    private final double KP = 1;
    private final double KI = 1;
    private final double KD = 1;

    public SlidesCalculator() {
       profile = null;
       tracker = null;
    }

    /**
     * Resets motion profiles for slide movement
     *
     * @param distance The distance for the motion profile
     * @param duration The duration of the motion
     * @param maxVelocity The maximum velocity that can be attained
     * @param maxAcceleration The maximum acceleration that can be attained
     * @param jerk The jerk value used in the motion profile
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
     *
     * @param state The state object used to get the slide motor velocities
     * @param instructions The instructions that the pid output values will be set in
     */
    public void process(State state, Instructions instructions) throws StatePropertyNotFoundException {
        HardwareManager hwManager = HardwareManager.getInstance();
        double avgSlidePosition = (hwManager.getLeftSlide().getCurrentPosition() +
                hwManager.getRightSlide().getCurrentPosition())/2;
        double avgSlideVelocity = (state.getValue(StateKeys.LEFT_SLIDE_SPEED) +
                state.getValue(StateKeys.RIGHT_SLIDE_SPEED)/2);
        MotionState motionState = new MotionState(avgSlideVelocity, 0, avgSlidePosition);

        instructions.setValue("slidePower", tracker.calculateOutput(motionState));
    }
}