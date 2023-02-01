package org.firstinspires.ftc.teamcode.inversekinematics;

import org.opencv.core.Mat;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.motion.inversekinematics.InverseKinematicsPositionCalculator;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;

/**
 * Used to calculate motor values for the arm subsystem
 */
public class ArmPositionsCalculator {
    // TODO: Tune these values
    private static final double L1 = 27.5;
    private static final double L2 = 28.25;
    private static final double SLIDE_HEIGHT_PERCENT = 1;

    /**
     * Returns the motor values for the arm given a target spot and the current pose of the robot
     * @param x The x-position of the target relative to the field plane
     * @param y The y-position of the target relative to the field plane
     * @param height The height of the target
     * @return An ArmState containing the target values for the arm
     */
    public static ArmState getArmPositions(double x, double y, double height) {
        double slidePos = height * SLIDE_HEIGHT_PERCENT;

        double rotationValue = InverseKinematicsPositionCalculator.calculateRotation(x, y);

        double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        double[] extensionValues =
                InverseKinematicsPositionCalculator.calculateTwoJoints(distance, height - slidePos, L1, L2);

        return new ArmState(slidePos, rotationValue, extensionValues[0], extensionValues[1]);
    }
}