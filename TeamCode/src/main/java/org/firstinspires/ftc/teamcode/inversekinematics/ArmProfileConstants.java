package org.firstinspires.ftc.teamcode.inversekinematics;

public class ArmProfileConstants {
    private static final double ROTATION_TORQUE = 2;
    private static final double BASE_TORQUE = 2.0/3.0;
    private static final double JOINT_TORQUE = 3.0/4.0;

    public static final double SLIDE_SECONDS_PER_CM = 15.0/11.2;
    public static final double ROTATION_SECONDS_PER_RADIAN = 0.6/(Math.PI*ROTATION_TORQUE);
    public static final double BASE_SECONDS_PER_RADIAN = 0.6/(Math.PI*BASE_TORQUE);
    public static final double JOINT_SECONDS_PER_RADIAN = 0.6/(Math.PI*JOINT_TORQUE);

    public static final double SLIDE_CM_TO_TICKS = 44.8/751.8;
    public static final double ROTATION_POWER_PER_RADIAN = 180/(300 * Math.PI * ROTATION_TORQUE); // Multiplied by torque reciprocal
    public static final double BASE_POWER_PER_RADIAN = 180/(300 * Math.PI * BASE_TORQUE); // Multiplied by torque reciprocal
    public static final double JOINT_POWER_PER_RADIAN = 180/(300 * Math.PI * JOINT_TORQUE); // Multiplied by torque reciprocal

    public static final double BUFFER_ANGLE = Math.toRadians(15);
}
