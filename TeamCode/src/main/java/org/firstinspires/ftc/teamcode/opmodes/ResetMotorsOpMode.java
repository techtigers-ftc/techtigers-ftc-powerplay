package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IUseHardware;

/**
 * An opmode used to rest the encoder and servo positions to zero.
 */
@TeleOp(name = "Reset Motor Zeros", group = "Calibration")
public class ResetMotorsOpMode extends LinearOpMode {

    @Override
    public void runOpMode() { // add throws InstructionPropertyNotFoundException
        HardwareManager.reset();
        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, new IUseHardware[]{});

        waitForStart();

        while (opModeIsActive()) {
            hwManager.getLeftHorizontalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            hwManager.getRightHorizontalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            hwManager.getLeftVerticalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            hwManager.getRightVerticalSlide().setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

            hwManager.getRotationServo().setPosition(0.5);
            hwManager.getLeftBaseServo().setPosition(0);
            hwManager.getRightBaseServo().setPosition(0);
            hwManager.getJointServo().setPosition(0);
            hwManager.getClawServo().setPosition(0.2);

            telemetry.addLine("Motors reset to zero!");
            telemetry.update();
        }
    }
}