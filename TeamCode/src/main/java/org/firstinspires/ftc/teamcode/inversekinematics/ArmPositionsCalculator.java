package org.firstinspires.ftc.teamcode.inversekinematics;

import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.motion.inversekinematics.InverseKinematicsPositionCalculator;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;

/**
 * Used to calculate motor values for the arm subsystem
 */
public class ArmPositionsCalculator {
    // TODO: Tune these values
    private static final double L1 = 30;
    private static final double L2 = 31;

    /**
     * Returns the motor values for the arm given a target spot and the current pose of the robot
     * @param x The x-position of the target
     * @param y The y-position of the target
     * @param height The height of the target
     * @param robotPose The current pose of the robot
     * @return An ArmState containing the target values for the arm
     */
    public static ArmState getArmPositions(double x, double y, double height, Pose2D robotPose) {
        double slidePos = height;
        double rotationValue = InverseKinematicsPositionCalculator.calculateRotation(x, y, robotPose);
        double[] extensionValues = InverseKinematicsPositionCalculator.calculateTwoJoints(x, y, L1, L2, robotPose);


        return new ArmState(slidePos, rotationValue, extensionValues[0], extensionValues[1]);
    }
}