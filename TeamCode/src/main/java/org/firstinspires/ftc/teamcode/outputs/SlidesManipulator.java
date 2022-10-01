package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class SlidesManipulator implements IOutput {
    private DcMotor leftSlide;
    private DcMotor rightSlide;

    public SlidesManipulator(DcMotor leftSlide, DcMotor rightSlide){
        this.leftSlide = leftSlide;
        this.rightSlide = rightSlide;
    }

    @Override
    public void update(Object instructions) throws StatePropertyNotFoundException {

    }
}
