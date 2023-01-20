package org.firstinspires.ftc.teamcode.inversekinematics;

import org.tinylog.Logger;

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
     * Returns the motor values for the arm given a junction and the current pose of the robot
     * @param junction The enumeration for a specific junction on the field
     * @param robotPose The current pose of the robot
     * @return An ArmState containing the target values for the arm
     */
    public static ArmState getArmPositions(Junction junction, Pose2D robotPose) {
        double slidePos = junction.armHeight.height;
        double rotationValue = InverseKinematicsPositionCalculator.calculateRotation(junction.x, junction.y, robotPose);
        double[] extensionValues = InverseKinematicsPositionCalculator.calculateTwoJoints(junction.x, junction.y, L1, L2);

        Logger.tag("telemetry").debug(rotationValue);


        return new ArmState(slidePos, rotationValue, extensionValues[0], extensionValues[1]);
    }
}