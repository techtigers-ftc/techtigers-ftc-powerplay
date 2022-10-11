package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputInstructions.DropperInstructions;

import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Controls the dropper on the robot
 */
public class DropperOutput implements IOutput<DropperInstructions> {
    private Servo dropperRotation;
    private Servo dropperExtension;
    private Servo dropperClaw;

    /**
     * Initialized the dropper servos
     * @param dropperRotation The servo that controls the dropper rotation
     * @param dropperExtension The servo that controls the dropper extension
     * @param dropperClaw The servo that controls the dropper claw
     */
    public DropperOutput(Servo dropperRotation, Servo dropperExtension, Servo dropperClaw) {
        this.dropperRotation = dropperRotation;
        this.dropperExtension = dropperExtension;
        this.dropperClaw = dropperClaw;
    }

    @Override
    public void update(DropperInstructions instructions) throws StatePropertyNotFoundException {
        this.dropperRotation.setPosition(instructions.dropperRotation);
        this.dropperExtension.setPosition(instructions.dropperExtension);
        this.dropperClaw.setPosition(instructions.dropperClaw);
    }
}
