package org.firstinspires.ftc.teamcode.output_instructions;

import team.techtigers.ftc.core.Instructions;

public class IntakeInstructions extends Instructions {
    public final double clawServoPos;
    public final double leftMotorPower;
    public final double rightMotorPower;


    public IntakeInstructions(Double clawServoPos, Double leftMotorPower, Double rightMotorPower) {
        this.leftMotorPower = leftMotorPower;
        this.clawServoPos = clawServoPos;
        this.rightMotorPower = rightMotorPower;

    }
}
