package team.techtigers.ftc.core.motion;

/**
 * A motion profile, described using several MotionSegments (specifically 5)
 */
public class MotionProfile {
    private final MotionSegment[] segments;
    public double duration;

    /**
     * Creates the motion profile
     *
     * @param segments The motion segments for the profile
     * @param duration The duration of the profile
     */
    public MotionProfile(MotionSegment[] segments, double duration) {
        this.segments = segments;
        this.duration = duration;
    }

    /**
     * Get the required MotionState at a given time
     *
     * @param time The given time
     * @return Return the required MotionState
     */
    public MotionState getMotionState(double time) {
        for (MotionSegment segment : this.segments) {
            if (time > segment.getDuration()) {
                time -= segment.getDuration();
            } else {
                return segment.getMotionState(time);
            }
        }
        return new MotionState(0, 0, 0);
    }
}