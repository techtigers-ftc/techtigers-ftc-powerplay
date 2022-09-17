package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;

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
        double power = instructions.getValue("drivePower");
        double direction = instructions.getValue("drivePower");

        return new DriveInstructions(power, direction);
    }

}
