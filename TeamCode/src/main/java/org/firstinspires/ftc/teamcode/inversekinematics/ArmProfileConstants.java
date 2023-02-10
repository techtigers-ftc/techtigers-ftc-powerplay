package org.firstinspires.ftc.teamcode.inversekinematics;

public class ArmProfileConstants {
    private static final double ROTATION_TORQUE = 1.0/2.0;
    private static final double BASE_TORQUE = 1.0/2.0;
    private static final double JOINT_TORQUE = 5.0/8.0;

    public static final double SLIDE_CM_PER_TICK = 44.8/751.8;
    public static final double ROTATION_POWER_PER_DEGREE = 1/(300 * ROTATION_TORQUE); // Multiplied by torque reciprocal
    public static final double BASE_POWER_PER_DEGREE = 1/(300 * BASE_TORQUE); // Multiplied by torque reciprocal
    public static final double JOINT_POWER_PER_DEGREE = 1/(300 * JOINT_TORQUE); // Multiplied by torque reciprocal

    public static final double SLIDE_SECONDS_PER_CM = 15.0/11.2;
    public static final double ROTATION_SECONDS_PER_POWER = 1.25/ROTATION_TORQUE;
    public static final double BASE_SECONDS_PER_POWER = 1.25/BASE_TORQUE;
    public static final double JOINT_SECONDS_PER_POWER = 1.25/JOINT_TORQUE;

//    public static final double BASE_PLAY_ANGLE = Math.toRadians(3.37);
    public static final double BASE_PLAY_ANGLE = 0;
    public static final double JOINT_PLAY_ANGLE = 0;
//    public static final double JOINT_BUFFER_ANGLE = Math.toRadians(2) + JOINT_PLAY_ANGLE;
    public static final double JOINT_BUFFER_ANGLE = 0;

}
