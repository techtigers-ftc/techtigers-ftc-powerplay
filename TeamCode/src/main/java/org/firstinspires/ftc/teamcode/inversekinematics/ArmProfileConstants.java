package org.firstinspires.ftc.teamcode.inversekinematics;

import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Class with constants to convert various measurements into motor commands
 */
public class ArmProfileConstants {
    public static final double ROTATION_TORQUE = 5.0 / 6.0;
    public static final double BASE_TORQUE = 1.0 / 2.0;
    public static final double JOINT_TORQUE = 1.0 / 2.0;
    public static final double WRIST_TORQUE = 4.0 / 3.0;

    public static final double SLIDE_CM_PER_TICK = SlideConstants.VERTICAL_SLIDE_MAX_CM / SlideConstants.VERTICAL_SLIDE_MAX_TICKS;

    public static final double ROTATION_POWER_PER_DEGREE = 0.2 / (248.75 * ROTATION_TORQUE); // Multiplied by torque reciprocal
    public static double BASE_POWER_PER_DEGREE = 1.0 / (320 * BASE_TORQUE);
    // Multiplied by torque reciprocal
    public static double JOINT_POWER_PER_DEGREE = 1.0 / (290 * JOINT_TORQUE); // Multiplied by torque reciprocal;

    public static final double WRIST_POWER_PER_DEGREE = 1.0 / (90.0 * WRIST_TORQUE); // Multiplied by torque reciprocal

    public static final double SLIDE_SECONDS_PER_CM = 1.0 / SlideConstants.VERTICAL_SLIDE_MAX_CM;
    public static final double ROTATION_SECONDS_PER_POWER = 0.75 / ROTATION_TORQUE;
    public static final double BASE_SECONDS_PER_POWER = 1.0 / BASE_TORQUE;
    public static final double JOINT_SECONDS_PER_POWER = 0.5 / JOINT_TORQUE;

}
