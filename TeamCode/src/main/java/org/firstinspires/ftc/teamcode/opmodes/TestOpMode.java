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
        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        Servo leftBase = HardwareManager.getInstance().getLeftBaseServo();
        Servo rightBase = HardwareManager.getInstance().getRightBaseServo();

        leftBase.setDirection(Servo.Direction.FORWARD);
        rightBase.setDirection(Servo.Direction.REVERSE);

        leftBase.setPosition(0);
        rightBase.setPosition(0);

        waitForStart();

        while (opModeIsActive()) {

            leftBase.setPosition(gamepad1.right_trigger);
            rightBase.setPosition(gamepad1.right_trigger);

            telemetry.update();
        }
    }
}