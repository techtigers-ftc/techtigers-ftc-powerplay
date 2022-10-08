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
    public double getVelocity(double time) {
        double timeSoFar = 0;
        for (MotionSegment segment : this.segments) {
            timeSoFar += segment.t;
            if (timeSoFar > time) {
                return segment.getVelocity(time - timeSoFar);
            }
        }
        return 0;
    }
}
