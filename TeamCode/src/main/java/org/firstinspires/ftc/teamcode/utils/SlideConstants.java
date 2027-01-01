package org.firstinspires.ftc.teamcode.utils;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmProfileConstants;

/**
 * Class containing limit constants for both sets of slides
 */
public class SlideConstants {
    public static double VERTICAL_SLIDE_MAX_TICKS = 2500;
    public static double VERTICAL_SLIDE_MAX_CM = 80.0;
    public static double VERTICAL_SLIDE_MIN_TICKS = 50;
    public static double VERTICAL_SLIDE_MIN_CM = VERTICAL_SLIDE_MIN_TICKS * ArmProfileConstants.SLIDE_CM_PER_TICK;

    public static double HORIZONTAL_SLIDE_MAX_TICKS = 1150;
    // TUNE
    public static double HORIZONTAL_SLIDE_MAX_CM = 95.0; // + 33

    public static double HORIZONTAL_SLIDE_MIN_TICKS = 30;
    public static double HORIZONTAL_SLIDE_MIN_CM = 0;
    public static double HORIZONTAL_CM_PER_TICK = HORIZONTAL_SLIDE_MAX_CM/HORIZONTAL_SLIDE_MAX_TICKS;
}
