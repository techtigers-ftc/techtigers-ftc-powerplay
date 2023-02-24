package org.firstinspires.ftc.teamcode.inversekinematics;

public class ArmProfileConstants {
    private static final double ROTATION_TORQUE = 5.0/6.0;
    private static final double BASE_TORQUE = 1.0/2.0;
    private static final double JOINT_TORQUE = 5.0/8.0;

    // TODO: Tune this for the amount of cm at full height divided by the ticks at the full height (1390)
    public static final double SLIDE_CM_PER_TICK = 85.0/1390.0;
    public static final double ROTATION_POWER_PER_DEGREE = 1.0/(285 * ROTATION_TORQUE); // Multiplied by torque reciprocal
    public static final double BASE_POWER_PER_DEGREE = 1.0/(250 * BASE_TORQUE); // Multiplied by torque reciprocal
    public static final double JOINT_POWER_PER_DEGREE = 1.0/(290 * JOINT_TORQUE); // Multiplied by torque reciprocal
    public static final double WRIST_POWER_PER_DEGREE = 1.0/90.0; // Multiplied by torque reciprocal

    public static final double SLIDE_SECONDS_PER_CM = 1.0/25.0;
    // Potentially 2 times speed
    public static final double ROTATION_SECONDS_PER_POWER = 0.75/ROTATION_TORQUE;
    public static final double BASE_SECONDS_PER_POWER = 1.0/BASE_TORQUE;
    public static final double JOINT_SECONDS_PER_POWER = 0.5/JOINT_TORQUE;

}
