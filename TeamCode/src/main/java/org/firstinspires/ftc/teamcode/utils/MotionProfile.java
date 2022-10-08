package org.firstinspires.ftc.teamcode.utils;

/**
 * A motion profile, described using several MotionSegments (specifically 7)
 */
public class MotionProfile {
    MotionSegment[] segments;

    public MotionProfile(MotionSegment[] segments) {
        this.segments = segments;
    }

    /**
     * Get the required velocity at a given time
     * @param time The given time
     * @return Return the required velocity
     */
    public MotionState getMotionState(double time) {
        double timeSoFar = 0;
        for (MotionSegment segment : this.segments) {
            timeSoFar += segment.duration;
            if (timeSoFar > time) {
                return segment.getMotionState(timeSoFar - time);
            }
        }
        throw new IllegalArgumentException("The time provided is greater than the duration of the motion profile.");
    }
}
