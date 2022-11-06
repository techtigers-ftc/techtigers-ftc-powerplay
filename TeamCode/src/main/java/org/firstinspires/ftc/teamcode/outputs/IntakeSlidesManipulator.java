package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeSlidesInstructions;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

import team.techtigers.ftc.core.IOutput;

/**
 * Controls the horizontal slides on the robot
 */

public class IntakeSlidesManipulator implements IOutput<IntakeSlidesInstructions>{
    private DcMotor leftIntakeSlide;
    private DcMotor rightIntakeSlide;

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
    public void update(IntakeSlidesInstructions instructions) throws StatePropertyNotFoundException{
        leftIntakeSlide.setPower(instructions.intakeSlidesPower);
        rightIntakeSlide.setPower(-instructions.intakeSlidesPower);
    }
}
