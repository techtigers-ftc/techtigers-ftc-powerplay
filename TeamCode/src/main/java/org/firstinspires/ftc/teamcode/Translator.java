package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;

import team.techtigers.ftc.core.Instructions;

/**
 * Converts the Instructions into individual instructions for all outputs
 */
public class Translator {
    /**
     * Creates instructions for the driver
     *
     * @param instructions The overall Instructions class
     * @return The instructions for the driver
     */
    public static DriveInstructions getDriveInstructions(Instructions instructions) {
        double powerX = instructions.getValue("drivePowerX");
        double powerY = instructions.getValue("drivePowerY");
        double turnPower = instructions.getValue("turnPower");

        return new DriveInstructions(powerX, powerY, turnPower);
    }

}
