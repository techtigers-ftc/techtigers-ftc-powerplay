package org.firstinspires.ftc.teamcode.outputs;

import android.transition.Slide;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.outputinstructions.ISlidesInstructions;
import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.utils.Pid;

/**
 * Controls the slides on the robot
 */
public class SlidesManipulatorOutput implements IOutput<ISlidesInstructions> {
    private DcMotor leftSlide;
    private DcMotor rightSlide;
    private final String name;
    boolean isRunning;
    private static final int TOLERANCE = 10;
    private Pid motionPID;
    /**
     * Initializes slide motors
     */
    public SlidesManipulatorOutput(String name) {
        this.name = name;
        this.isRunning = false;
        this.motionPID = new Pid(0.01, 0, 5);
    }

    @Override
    public void update(ISlidesInstructions instructions) throws StatePropertyNotFoundException {
//        instructions.
        double error = instructions.getSlidePosition() - leftSlide.getCurrentPosition();
        if (this.isRunning) {
            boolean outOfBounds = this.name.equals("horizontal") ? leftSlide.getCurrentPosition() >= SlideConstants.HORIZONTAL_SLIDE_MAX_TICKS
                    || leftSlide.getCurrentPosition() <= SlideConstants.HORIZONTAL_SLIDE_MIN_TICKS : leftSlide.getCurrentPosition() >= SlideConstants.VERTICAL_SLIDE_MAX_TICKS
                    || leftSlide.getCurrentPosition() <= SlideConstants.VERTICAL_SLIDE_MIN_TICKS;
            if (Math.abs(error) <= TOLERANCE || outOfBounds) {
                leftSlide.setPower(0);
                rightSlide.setPower(0);
                this.isRunning = false;
            }
            double slidePower = this.motionPID.calculateOutput(error);
            leftSlide.setPower(slidePower);
            rightSlide.setPower(slidePower);

            //        if bad then check hwmanager for direction of slides

        } else {
            if (Math.abs(error) > TOLERANCE) {
                this.motionPID.reset();
                this.isRunning = true;
            }
            leftSlide.setPower(0);
            rightSlide.setPower(0);
        }




//        leftSlide.setTargetPosition((int) instructions.getSlidePosition());
//        rightSlide.setTargetPosition((int) instructions.getSlidePosition());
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
