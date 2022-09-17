package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;

import team.techtigers.ftc.core.Instructions;

/**
 * Converts the Instructions into individual instructions for all outputs
 */
public class Translator {
    /**
     * Creates instructions for the driver
     * @param instructions The overall Instructions class
     * @return The instructions for the driver
     */
    public static DriveInstructions getDriveInstructions(Instructions instructions){
        double power = Translator.getProperty(instructions, "drivePower");
        double direction = Translator.getProperty(instructions, "driveDirection");

        return new DriveInstructions(power, direction);
    }

    /**
     * Checks each property in the Instructions class for typos and errors
     * @param instructions The Instructions
     * @param key The key of the value requested
     * @return The value from the Instructions
     */
    private static double getProperty(Instructions instructions, String key){
        try{
            double property = instructions.getValue(key);
            return property;
        } catch (Exception e){
            throw new IllegalArgumentException("Key: " + key + " is invalid. (Param 2)");
        }
    }
}
