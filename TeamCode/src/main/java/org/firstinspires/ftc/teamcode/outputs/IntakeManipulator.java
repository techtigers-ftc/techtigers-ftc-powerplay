package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;

import team.techtigers.ftc.core.StatePropertyNotFoundException;

import team.techtigers.ftc.core.IOutput;


public class IntakeManipulator implements IOutput<IntakeInstructions>{
    private Servo leftIntakeServo;
    private Servo rightIntakeServo;


    public IntakeManipulator(Servo leftIntakeServo, Servo rightIntakeServo){
        this.leftIntakeServo = leftIntakeServo;
        this.rightIntakeServo = rightIntakeServo;
    }
    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException {
        this.leftIntakeServo.setPosition(instructions.intakePower);
        this.rightIntakeServo.setPosition(instructions.intakePower);
    }
}
