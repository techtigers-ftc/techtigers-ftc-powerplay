package org.firstinspires.ftc.teamcode.utils;

public class MotionProfileBuilder {
    double d;
    double t;
    double V_max;
    double A_max;
    double j;
    double V_peak;
    double a_r;
    double t_a;
    double t_c;
    double maxAcc;
    double t_jAdj;
    double t_zAdj;

    public MotionProfileBuilder(double distance, double timeTaken, double maxVelocity, double maxAcceleration, double jerk) {
        this.d = distance;
        this.t = timeTaken;
        this.V_max = maxVelocity;
        this.A_max = maxAcceleration;
        this.j = jerk;
    }

    /**
     * Initialize the properties of the Motion Profile for future use
     */
    public void init() {
        this.V_peak = 2 * d / t;
        this.a_r = 2 * Math.pow(V_max, 2) / (t * (2 * V_max - V_peak));
        this.t_a = t - d / V_max;
        this.t_c = 2 * d / V_max - t;
        double discriminant = Math.pow(t_a, 2) - 4 * a_r * t_a / j;
        if (discriminant < 0) {
            throw new IllegalArgumentException("Impossible to create a motion profile with given values. Try increasing jerk.");
        }
        this.maxAcc = j * (t_a + Math.sqrt(discriminant)) / 2;
        this.t_jAdj = this.maxAcc/this.j;
        this.t_zAdj = this.t_a - 2 * this.t_jAdj;
        if (2 * this.t_jAdj > this.t_a) {
            throw new IllegalArgumentException("Impossible to create a motion profile with given values. Try increasing jerk.");
        }
    }

    /**
     * Build the motion profile
     * @return the required motion profile
     */
    public MotionProfile build() {
        init();
        MotionSegment m1 = new MotionSegment(0, 0, 0, this.j, this.t_jAdj);
        MotionState m1Final = m1.getFinalMotionState();
        MotionSegment m2 = new MotionSegment(m1Final.VELOCITY, m1Final.ACCELERATION, m1Final.POSITION, 0, this.t_zAdj);
        MotionState m2Final = m2.getFinalMotionState();
        MotionSegment m3 = new MotionSegment(m2Final.VELOCITY, m2Final.ACCELERATION, m2Final.POSITION, -this.j, this.t_jAdj);
        MotionState m3Final = m3.getFinalMotionState();
        MotionSegment m4 = new MotionSegment(m3Final.VELOCITY, m3Final.ACCELERATION, m3Final.POSITION, 0, this.t_c);
        MotionState m4Final = m4.getFinalMotionState();
        MotionSegment m5 = new MotionSegment(m4Final.VELOCITY, m4Final.ACCELERATION, m4Final.POSITION, -this.j, this.t_jAdj);
        MotionState m5Final = m5.getFinalMotionState();
        MotionSegment m6 = new MotionSegment(m5Final.VELOCITY, m5Final.ACCELERATION, m5Final.POSITION, 0, this.t_zAdj);
        MotionState m6Final = m6.getFinalMotionState();
        MotionSegment m7 = new MotionSegment(m6Final.VELOCITY, m6Final.ACCELERATION, m6Final.POSITION, this.j, this.t_jAdj);

        MotionSegment[] segments =  new MotionSegment[]{
            m1, m2, m3, m4, m5, m6, m7
        };

        return new MotionProfile(segments);
    }
}