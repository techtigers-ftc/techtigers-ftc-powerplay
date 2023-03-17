package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

@TeleOp(name = "TestOpMode", group = "TEST")
public class TestOpmode extends DefaultOpmode {
    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("Left Encoder Ticks", HardwareManager.getInstance().getRightBack().getCurrentPosition());
        telemetry.addData("Right Encoder Ticks", HardwareManager.getInstance().getLeftFront().getCurrentPosition());
        telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition());
        telemetry.addData("Vertical Slide ticks", HardwareManager.getInstance().getRightVerticalSlide().getCurrentPosition());
    }

}
