package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;

import team.techtigers.ftc.core.Instructions;

import static junit.framework.TestCase.assertEquals;

public class TranslatorTest {
    @Test
    @DisplayName("Get Drive Instructions")
    public void testGetDriveInstructions() {
        Instructions instructions = new Instructions();

        double drivePowerX = 3;
        double drivePowerY = 5;
        double turnPower = 7;

        instructions.setValue("drivePowerX", drivePowerX);
        instructions.setValue("drivePowerY", drivePowerY);
        instructions.setValue("turnPower", turnPower);

        DriveInstructions driveInstructions = Translator.getDriveInstructions(instructions);

        assertEquals(driveInstructions.drivePowerX, drivePowerX);
        assertEquals(driveInstructions.drivePowerY, drivePowerY);
        assertEquals(driveInstructions.turnPower, turnPower);
    }
}
