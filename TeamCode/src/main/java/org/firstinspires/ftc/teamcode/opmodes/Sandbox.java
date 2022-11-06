package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;
import org.tinylog.Logger;

import java.io.IOException;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;


@TeleOp(name = "SANDBOX", group = "SANDBOX")
public class Sandbox extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.reset();
        State.reset();

        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        HardwareManager hwManager = HardwareManager.getInstance();

        hwManager.resetEncoders();
        InputBuilder builder = new InputBuilder();


        Servo leftServo = hardwareMap.get(Servo.class, "left_servo");
        Servo rightServo = hardwareMap.get(Servo.class, "right_servo");

        IInput root = builder.createInputs();
        State state = State.getInstance();
        root.init(state);

        DebugServer server = new DebugServer(state);
        server.start();

        double servoPower;

        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();

        while(opModeIsActive()){
            servoPower = -gamepad1.left_trigger/2 + 0.5 + gamepad1.right_trigger/2;

            leftServo.setPosition(servoPower);
            rightServo.setPosition(0.5 - (servoPower-0.5));


            telemetry.update();
        }
    }
}
