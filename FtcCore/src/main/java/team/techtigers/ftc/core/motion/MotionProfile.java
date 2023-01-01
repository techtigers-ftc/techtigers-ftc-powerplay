package team.techtigers.ftc.core.motion;

/**
 * A motion profile, described using several MotionSegments (specifically 7)
 */
public class MotionProfile {
    private final MotionSegment[] segments;
    public double duration;

    /**
     * Creates the motion profile
     * @param segments The motion segments for the profile
     * @param duration The duration of the profile
     */
    public MotionProfile(MotionSegment[] segments, double duration) {
        this.segments = segments;
        this.duration = duration;
    }

    /**
     * Get the required MotionState at a given time
     * @param time The given time
     * @return Return the required MotionState
     */
    public MotionState getMotionState(double time) {
        double timeSoFar = this.segments[0].getDuration();
        double lastTimeSoFar = 0;
        for (int i = 1; i<5; i++) {
            if (timeSoFar > time) {
                return this.segments[i-1].getMotionState(time - lastTimeSoFar);
            }
            timeSoFar += this.segments[i].getDuration();
            lastTimeSoFar += this.segments[i-1].getDuration();

        }
        return new MotionState(0, 0, 0);
    }
}
