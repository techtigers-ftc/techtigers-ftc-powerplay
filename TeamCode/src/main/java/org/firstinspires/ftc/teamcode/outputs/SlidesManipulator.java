package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;

import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Controls the vertical slides on the robot
 */
public class SlidesManipulator implements IOutput<SlidesInstructions> {
    private DcMotor leftSlide;
    private DcMotor rightSlide;

    /**
     * Initializes slide motors
     * @param leftSlide The left slide motor
     * @param rightSlide The right slide motor
     */
    public SlidesManipulator(DcMotor leftSlide, DcMotor rightSlide){
        this.leftSlide = leftSlide;
        this.rightSlide = rightSlide;
    }

    @Override
    public void update(SlidesInstructions instructions) throws StatePropertyNotFoundException {
        leftSlide.setPower(-instructions.slidePower);
        rightSlide.setPower(instructions.slidePower);
    }
}
