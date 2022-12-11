package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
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
        DcMotor leftBase = hardwareMap.dcMotor.get("left_horizontal_slide");
        DcMotor rightBase = hardwareMap.dcMotor.get("right_horizontal_slide");

        leftBase.setDirection(DcMotor.Direction.REVERSE);
        rightBase.setDirection(DcMotor.Direction.FORWARD);

        leftBase.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightBase.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftBase.setTargetPosition(0);
        rightBase.setTargetPosition(0);

        leftBase.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightBase.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        waitForStart();

        while (opModeIsActive()) {

            leftBase.setPower(1);
            rightBase.setPower(1);

            leftBase.setTargetPosition((int) (leftBase.getTargetPosition() + (-gamepad1.left_trigger  + gamepad1.right_trigger)*20));
            rightBase.setTargetPosition((int) (rightBase.getTargetPosition() + (-gamepad1.left_trigger  + gamepad1.right_trigger)*20));

            telemetry.update();
        }
    }
}