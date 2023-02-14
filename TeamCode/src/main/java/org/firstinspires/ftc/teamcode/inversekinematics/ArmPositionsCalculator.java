package org.firstinspires.ftc.teamcode.inversekinematics;

import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.inversekinematics.InverseKinematicsPositionCalculator;

/**
 * Used to calculate motor values for the arm subsystem
 */
public class ArmPositionsCalculator {
    // TODO: Tune these values
    private static final double L1 = 25.5;
    private static final double L2 = 25.5;
    private static final double SLIDE_MAX = 80;
    private static final double SLIDE_MIN = 0;

    /**
     * Returns the motor values for the arm given a target spot and the current pose of the robot
     * @param x The x-position of the target relative to the field plane
     * @param y The y-position of the target relative to the field plane
     * @param height The height of the target
     * @return An ArmState containing the target values for the arm
     */
    public static ArmState getArmPositions(double x, double y, double height) throws ProfileCalculationException {
        double slidePos = Math.min(SLIDE_MAX, height);

        double rotationValue = InverseKinematicsPositionCalculator.calculateRotation(x, y);

        double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        if (distance > L1 + L2) {
            throw new ProfileCalculationException("IK length is too much. Reduce targeted distance");
        }
        double[] extensionValues =
                InverseKinematicsPositionCalculator.calculateTwoJoints(distance, height - slidePos, L1, L2);

        if (x < 5 && y < 5) {
            extensionValues[0] = Math.PI/2;
            extensionValues[1] = Math.PI;
        }

        return new ArmState(slidePos, rotationValue, extensionValues[0], extensionValues[1]);
    }
}