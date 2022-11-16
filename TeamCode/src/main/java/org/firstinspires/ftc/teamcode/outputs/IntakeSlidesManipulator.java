package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;

import team.techtigers.ftc.core.StatePropertyNotFoundException;

import team.techtigers.ftc.core.outputs.IOutput;

/**
 * Controls the horizontal slides on the robot
 */

public class IntakeSlidesManipulator implements IOutput<IntakeInstructions>{
    private final DcMotor leftIntakeSlide;
    private final DcMotor rightIntakeSlide;

    /**
     * Initializes slide motors
     * @param leftIntakeSlide The left slide motor
     * @param rightIntakeSlide The right slide motor
     */
    public IntakeSlidesManipulator(DcMotor leftIntakeSlide, DcMotor rightIntakeSlide){
        this.leftIntakeSlide = leftIntakeSlide;
        this.rightIntakeSlide = rightIntakeSlide;
    }

    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException{
        leftIntakeSlide.setPower(instructions.getSlidePower());
        rightIntakeSlide.setPower(-instructions.getSlidePower());
    }
}
