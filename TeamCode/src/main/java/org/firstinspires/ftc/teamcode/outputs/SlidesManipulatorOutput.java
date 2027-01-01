package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.outputinstructions.ISlidesInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Controls the slides on the robot
 */
public class SlidesManipulatorOutput implements IOutput<ISlidesInstructions> {
    private DcMotor leftSlide;
    private DcMotor rightSlide;
    private final String name;

    /**
     * Initializes slide motors
     */
    public SlidesManipulatorOutput(String name) {
        this.name = name;
    }

    @Override
    public void update(ISlidesInstructions instructions) throws StatePropertyNotFoundException {
        if (name.equals("vertical")) {
            updateVertical(instructions);
        } else {
            updateHorizontal(instructions);
        }
    }

    private void updateVertical(ISlidesInstructions instructions) throws StatePropertyNotFoundException {
        double slideAverage = (leftSlide.getCurrentPosition() + rightSlide.getCurrentPosition())/2;
        double slideChange = Math.abs(instructions.getSlidePosition() - slideAverage);

//        if (slideChange < 10 && slideAverage < 500) {
//            leftSlide.setTargetPosition(leftSlide.getCurrentPosition());
//            rightSlide.setTargetPosition(rightSlide.getCurrentPosition());
//        } else {
            leftSlide.setTargetPosition((int) Math.max(instructions.getSlidePosition(), 0));
            rightSlide.setTargetPosition((int) Math.max(instructions.getSlidePosition(), 0));
//        }
    }

    private void updateHorizontal(ISlidesInstructions instructions) throws StatePropertyNotFoundException {
        double slideAverage = (leftSlide.getCurrentPosition() + rightSlide.getCurrentPosition())/2;
        double slideChange = Math.abs(instructions.getSlidePosition() - slideAverage);

        if (slideChange > 10) {
            leftSlide.setTargetPosition((int) instructions.getSlidePosition());
            rightSlide.setTargetPosition((int) instructions.getSlidePosition());
        } else {
            leftSlide.setTargetPosition(Math.max(leftSlide.getCurrentPosition(), 0));
            rightSlide.setTargetPosition(Math.max(rightSlide.getCurrentPosition(), 0));
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        if (name.equals("horizontal")) {
            return new Hardware[]{Hardware.LEFT_HORIZONTAL_SLIDE, Hardware.RIGHT_HORIZONTAL_SLIDE};
        } else if (name.equals("vertical")) {
            return new Hardware[]{Hardware.LEFT_VERTICAL_SLIDE, Hardware.RIGHT_VERTICAL_SLIDE};
        }
        return new Hardware[]{
                Hardware.LEFT_HORIZONTAL_SLIDE,
                Hardware.RIGHT_HORIZONTAL_SLIDE,
                Hardware.LEFT_VERTICAL_SLIDE,
                Hardware.RIGHT_VERTICAL_SLIDE};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        if (name.equals("horizontal")) {
            leftSlide = (DcMotor) hardwareManager.getHardware(Hardware.LEFT_HORIZONTAL_SLIDE);
            rightSlide = (DcMotor) hardwareManager.getHardware(Hardware.RIGHT_HORIZONTAL_SLIDE);
        } else if (name.equals("vertical")) {
            leftSlide = (DcMotor) hardwareManager.getHardware(Hardware.LEFT_VERTICAL_SLIDE);
            rightSlide = (DcMotor) hardwareManager.getHardware(Hardware.RIGHT_VERTICAL_SLIDE);
        }
    }
}
