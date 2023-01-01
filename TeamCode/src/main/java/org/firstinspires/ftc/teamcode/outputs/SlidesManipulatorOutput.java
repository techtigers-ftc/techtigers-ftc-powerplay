package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.outputinstructions.ISlidesInstructions;

import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Controls the vertical slides on the robot
 */
public class SlidesManipulatorOutput implements IOutput<ISlidesInstructions> {
    private final DcMotor leftSlide;
    private final DcMotor rightSlide;

    /**
     * Initializes slide motors
     * @param leftSlide The left slide motor
     * @param rightSlide The right slide motor
     */
    public SlidesManipulatorOutput(DcMotor leftSlide, DcMotor rightSlide){
        this.leftSlide = leftSlide;
        this.rightSlide = rightSlide;
    }

    @Override
    public void update(ISlidesInstructions instructions) throws StatePropertyNotFoundException {
        leftSlide.setPower(instructions.getSlidePower());
        rightSlide.setPower(instructions.getSlidePower());

        leftSlide.setTargetPosition((int) instructions.getSlidePosition());
        rightSlide.setTargetPosition((int) instructions.getSlidePosition());
    }
}
