package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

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

        leftVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        leftVerticalSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightVerticalSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        double slidePower;
        double targetPosition = 0;
        String mode = "use_encoder";
        double buttonPower;

        waitForStart();

        while (opModeIsActive()) {
            buttonPower = -gamepad1.left_trigger + gamepad1.right_trigger;

            if (gamepad1.a) {
                mode = "to_position";

                leftVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                rightVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            } else if (gamepad1.b) {
                mode = "use_encoder";

                leftVerticalSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                rightVerticalSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }


            if (mode == "use_encoder") {
                slidePower = buttonPower;
            } else {

                slidePower = (buttonPower)/ Math.abs(buttonPower) * 0.5;

                slidePower = (buttonPower == 0)? 0.5: slidePower;

                targetPosition += (buttonPower) * 10;
                targetPosition = Math.max(targetPosition, 0);

                if (gamepad1.x) {
                    targetPosition = 0;
                }

                telemetry.addData("Target Pos", targetPosition);
            }


            leftVerticalSlide.setPower(slidePower);
            rightVerticalSlide.setPower(slidePower);

            leftVerticalSlide.setTargetPosition((int) targetPosition);
            rightVerticalSlide.setTargetPosition((int) targetPosition);

            telemetry.addData("Mode", mode);
            telemetry.addData("Power", slidePower);

            telemetry.update();
        }
    }
}