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
        MotionState motionState;
        double timeSoFar = this.segments[0].getDuration();
        double lastTimeSoFar = 0;
        for (int i = 1; i<7; i++) {
            if (timeSoFar > time) {
                return this.segments[i-1].getMotionState(time - lastTimeSoFar);
            }
            timeSoFar += this.segments[i].getDuration();
            lastTimeSoFar += this.segments[i-1].getDuration();

        }
        throw new IllegalArgumentException("The time provided is greater than the duration of the motion profile.");
    }
}
