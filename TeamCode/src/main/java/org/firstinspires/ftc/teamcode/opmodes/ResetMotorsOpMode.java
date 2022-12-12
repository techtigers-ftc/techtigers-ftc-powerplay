package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

/**
 * This is the base OpMode that will run
 */
@TeleOp(name = "Reset Motor zeros", group = "Test")
public class ResetMotorsOpMode extends LinearOpMode {

    @Override
    public void runOpMode() { // add throws InstructionPropertyNotFoundException
        HardwareManager.reset();
        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");

        waitForStart();

        while (opModeIsActive()) {
            hwManager.getLeftHorizontalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            hwManager.getRightHorizontalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            hwManager.getLeftVerticalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            hwManager.getRightVerticalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

            telemetry.addLine("Motors reset to zero!");
            telemetry.update();
        }
    }
}