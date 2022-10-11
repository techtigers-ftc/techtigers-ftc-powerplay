package org.firstinspires.ftc.teamcode;

import androidx.core.widget.TextViewCompat;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputInstructions.DropperInstructions;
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
    @DisplayName("Get Dropper Instructions")
    public void testGetDropperInstructions() {
        Instructions instructions = new Instructions();

        double dropperRotation = 1;
        double dropperExtension = 0;
        double dropperClaw = 0.5;

        instructions.setValue("dropperRotation", dropperRotation);
        instructions.setValue("dropperExtension", dropperExtension);
        instructions.setValue("dropperClaw", dropperClaw);

        DropperInstructions dropperInstructions = Translator.getDropperInstructions(instructions);

        assertEquals(dropperInstructions.dropperRotation, dropperRotation);
        assertEquals(dropperInstructions.dropperExtension, dropperExtension);
        assertEquals(dropperInstructions.dropperClaw, dropperClaw);
    }
}
