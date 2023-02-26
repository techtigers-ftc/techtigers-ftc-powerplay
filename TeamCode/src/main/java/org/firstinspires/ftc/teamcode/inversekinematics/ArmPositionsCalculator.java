package org.firstinspires.ftc.teamcode.inversekinematics;

import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.inversekinematics.InverseKinematicsPositionCalculator;

/**
 * Used to calculate motor values for the arm subsystem
 */
public class ArmPositionsCalculator {
    // TODO: Tune these values
    private static final double L1 = 27.280;
    private static final double L2 = 27.5;
    private static final double CLAW_LENGTH = 10;
    private static final double SLIDE_MAX = 78;
    private static final double SLIDE_MIN = 0;

    /**
     * Returns the motor values for the arm given a target spot and the current pose of the robot
     * @param x The x-position of the target relative to the field plane
     * @param y The y-position of the target relative to the field plane
     * @param height The height of the target
     * @param currentHeading The current heading of the robot
     * @return An ArmState containing the target values for the arm
     */
    public static ArmState getArmPositions(double x, double y, double height, double currentHeading) {
        double slidePos = Math.max(Math.min(SLIDE_MAX, height), SLIDE_MIN);

        double rotationValue = InverseKinematicsPositionCalculator.calculateRotation(x, y, currentHeading);

        double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2)) - CLAW_LENGTH;
        if (distance > L1 + L2) {
            distance = L1 + L2;
        }
        double[] extensionValues =
                InverseKinematicsPositionCalculator.calculateTwoJoints(distance, height - slidePos, L1, L2);

        if (Math.abs(x) < 5 && Math.abs(y) < 5) {
            extensionValues[0] = Math.PI/2;
            extensionValues[1] = Math.PI;
        }
        if (Double.isNaN(extensionValues[0]) || Double.isNaN(extensionValues[1])) {
            extensionValues[0] = Math.PI/2;
            extensionValues[1] = Math.PI;
        }

        System.out.printf("x, y, z = %f, %f, %f \n", x, y, height);
        System.out.printf("slide, rot, base, joint = %f, %f, %f, %f \n", slidePos, rotationValue, extensionValues[0], extensionValues[1]);
        return new ArmState(slidePos, rotationValue, extensionValues[0], extensionValues[1], 0);
    }
}