//package org.firstinspires.ftc.teamcode.utils;
//
//class Vector {
//    double x;
//    double y;
//    Vector(double x, double y){
//        this.x = x;
//        this.y = y;
//    }
//}
//
//public class MotionProfileBuilder {
//    double d;
//    double t;
//    double V_max;
//    double A_max;
//    double j;
//    double V_peak;
//    double a_r;
//    double t_a;
//    double t_c;
//    double maxAcc;
//    double t_j;
//    double t_z;
//
//    public MotionProfileBuilder(double distance, double timeTaken, double maxVelocity, double maxAcceleration, double jerk) {
//        this.d = distance;
//        this.t = timeTaken;
//        this.V_max = maxVelocity;
//        this.A_max = maxAcceleration;
//        this.j = jerk;
//    }
//
//    public void init() {
//        this.V_peak = 2 * d / t;
//        this.a_r = 2 * Math.pow(V_max, 2) / (t * (2 * V_max - V_peak));
//        this.t_a = t - d / V_max;
//        this.t_c = 2 * d / V_max - t;
//        double discriminant = Math.pow(t_a, 2) - 4 * a_r * t_a / j;
//        if (discriminant < 0) {
//            throw new IllegalArgumentException("Impossible to create a motion profile with given values. Try increasing jerk.");
//        }
//        double maxAcc = j * (t_a + Math.sqrt(discriminant)) / 2;
//        this.t_j = this.a_r / this.j;
//        if (2 * this.t_j > this.t_a) {
//            throw new IllegalArgumentException("Impossible to create a motion profile with given values. Try increasing jerk.");
//        }
//        this.t_z = t_a - 2 * this.t_j;
//    }
//
//    public double triArea(double time) {
//        return Math.pow(maxAcc, 4) / (2 * Math.pow(j, 3) * Math.pow(time, 2));
//    }
//
//    public double getVelocityVector(double time) throws IllegalArgumentException {
//        if (time <= t_a) {
//            return triArea(time);
//        } else if (time <= t_a + t_c) {
//            return triArea(maxAcc / j) + (time - maxAcc / j) * maxAcc;
//        } else if (time <= 2 * t._a + t_c){
//            return triArea(maxAcc / j) + (t_a - 2 * maxAcc / j) * maxAcc + Math.pow(maxAcc, 2) / j - triArea(2 * t_a - t - maxAcc / j);
//        } else {
//            throw new IllegalArgumentException("Given time greater than allowed time.");
//        }
//    }
//
//    public MotionSegment[] buildMotionProfile() {
//        return new MotionSegment[]{
//                new MotionSegment(0, 0, this.j, this.t_j, 0),
//                new MotionSegment(0, 0, 0, 0, 0)
//
//        };
//    }
//
//}
