package org.firstinspires.ftc.teamcode.output_instructions;

import team.techtigers.ftc.core.Instructions;

public class ServoTestInstructions extends Instructions {
    public final double clawServoPos;
    public final double leftMotorPower;
    public final double rightMotorPower;


    public ServoTestInstructions(Double clawServoPos, Double leftMotorPower, Double rightMotorPower) {
        this.leftMotorPower = leftMotorPower;
        this.clawServoPos = clawServoPos;
        this.rightMotorPower = rightMotorPower;

    }
}
