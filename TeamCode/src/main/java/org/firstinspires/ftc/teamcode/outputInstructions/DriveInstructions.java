package org.firstinspires.ftc.teamcode.outputInstructions;

/**
 * Contains the instructions for the driver
 */
public class DriveInstructions {
    public final double  drivePower;
    public final double driveDirection;

    /**
     * Initializes the drive values
     * @param drivePower How much power the robot drives at
     * @param driveDirection The direction the robot drives
     */
    public DriveInstructions(double drivePower, double driveDirection) {
        this.drivePower = drivePower;
        this.driveDirection = driveDirection;
    }
}
