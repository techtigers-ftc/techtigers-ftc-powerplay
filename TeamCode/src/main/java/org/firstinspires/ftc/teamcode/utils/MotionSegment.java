package org.firstinspires.ftc.teamcode.utils;

/**
 * A part of a motion profile, described using its initial conditions (in velocity and acceleration)
 * and its jerk and duration
 */
public class MotionSegment {
    double iV; // initial velocity
    double iA; // initial acceleration
    double J; // jerk
    double t; // time for this segment
    public MotionSegment(double initialVelocity, double initialAcceleration, double jerk, double time) {
        this.iV = initialVelocity;
        this.iA = initialAcceleration;
        this.J = jerk;
        this.t = time;
    }

    /**
     * Get the required velocity at a given time from the beginning of this segment
     * @param time The required time
     * @return Return the required velocity
     */
    public double getVelocity(double time) {
        return (this.iA + this.J * time / 4) * time + iV;
        // derivation of this:
        // Acceleration is the integral of jerk. Jerk here is a constant function with slope j.
        // Therefore acceleration is the area of a trapezoid with parallel sides
        // iA and iA + j * time, and height time.
        // So the area is (iA + iA + j * time)/2 = iA + j * time / 2
        // Now we must integrate this function and then add the iV to find velocity.
        // Integrating, we get iA  * time + j * time^2 / 4  = (iA + j*time/4)*time
        // Now, we just add iV, getting the final result of (iA + j*time/4)*time+iV
    }
}
