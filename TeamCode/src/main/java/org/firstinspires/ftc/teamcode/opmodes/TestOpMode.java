package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.IInput;

/**
 * This is the base OpMode that will run
 */
@TeleOp(name = "Test slides", group = "Test")
public class TestOpMode extends LinearOpMode {

    @Override
    public void runOpMode() { // add throws InstructionPropertyNotFoundException
        DcMotor leftVerticalSlide = hardwareMap.get(DcMotor.class, "left_vertical_slide");
        DcMotor rightVerticalSlide = hardwareMap.get(DcMotor.class, "right_vertical_slide");

        leftVerticalSlide.setDirection(DcMotorSimple.Direction.FORWARD);
        rightVerticalSlide.setDirection(DcMotorSimple.Direction.REVERSE);

        leftVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftVerticalSlide.setTargetPosition(0);
        rightVerticalSlide.setTargetPosition(0);

        leftVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        double slidePower = 0.5;
        double targetPosition = 0;
        String mode = "to_position";
        double buttonPower;

        ElapsedTime debounceTime = new ElapsedTime();

        waitForStart();

        while (opModeIsActive()) {

            if (debounceTime.seconds() > 0.3) {
                if (gamepad1.dpad_down) {
                    targetPosition -= 50;
                    debounceTime.reset();
                } else if (gamepad1.dpad_up) {
                    targetPosition += 50;
                    debounceTime.reset();
                }

                if (gamepad1.dpad_left) {
                    slidePower -= 0.05;
                    debounceTime.reset();
                } else if (gamepad1.dpad_right) {
                    slidePower += 0.05;
                    debounceTime.reset();
                }
            }

            if (gamepad1.x) {
                targetPosition = 0;
                slidePower = 0.5;
            }

            if (gamepad1.y) {
                targetPosition = 1100;
                slidePower = 0.5;
            }

            if (gamepad1.a) {
                leftVerticalSlide.setTargetPosition((int) targetPosition);
                rightVerticalSlide.setTargetPosition((int) targetPosition);

                leftVerticalSlide.setPower(slidePower);
                rightVerticalSlide.setPower(slidePower);

                debounceTime.reset();
            }


            telemetry.addData("Power", slidePower);
            telemetry.addData("Target Pos", targetPosition);

            telemetry.update();
        }
    }
}