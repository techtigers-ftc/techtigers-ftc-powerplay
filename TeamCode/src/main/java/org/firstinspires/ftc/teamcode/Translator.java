package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;

import team.techtigers.ftc.core.Instructions;

public class Translator {
    public static DriveInstructions getDriveInstructions(Instructions instructions){
        double power = Translator.getProperty(instructions, "drivePower");
        double direction = Translator.getProperty(instructions, "driveDirection");

        return new DriveInstructions(power, direction);
    }

    private static double getProperty(Instructions instructions, String key){
        try{
            double property = instructions.getValue(key);
            return property;
        } catch (Exception e){
            throw new IllegalArgumentException("Key: " + key + " is invalid. (Param 2)");
        }
    }
}
