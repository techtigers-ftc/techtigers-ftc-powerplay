package org.firstinspires.ftc.teamcode;

import androidx.core.widget.TextViewCompat;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputInstructions.SlidesInstructions;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulator;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;

import team.techtigers.ftc.core.Instructions;
import team.techtigers.ftc.core.debug.Client;
import team.techtigers.ftc.core.debug.ClientList;

import static junit.framework.TestCase.assertEquals;

public class TranslatorTest {
    @Test
    @DisplayName("Get Drive Instructions")
    public void testGetDriveInstructions() {
        Instructions instructions = new Instructions();

        double drivePowerX = 1;
        double drivePowerY = -1;
        double turnPower = 0.5;

        instructions.setValue("drivePowerX", drivePowerX);
        instructions.setValue("drivePowerY", drivePowerY);
        instructions.setValue("turnPower", turnPower);

        DriveInstructions driveInstructions = Translator.getDriveInstructions(instructions);

        assertEquals(driveInstructions.drivePowerX, drivePowerX);
        assertEquals(driveInstructions.drivePowerY, drivePowerY);
        assertEquals(driveInstructions.turnPower, turnPower);
    }

    @Test
    @DisplayName("Get Slides Instructions")
    public void testGetSlidesInstructions() {
        Instructions instructions = new Instructions();

        double slidePower = 3;

        instructions.setValue("slidePower", slidePower);

        SlidesInstructions slidesInstructions = Translator.getSlidesInstructions(instructions);

        assertEquals(slidesInstructions.slidePower, slidePower);
    }
}
