package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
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
    public void runOpMode() throws InterruptedException {
        HardwareManager.reset();
        State.reset();

        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        HardwareManager hwManager = HardwareManager.getInstance();
        InputBuilder builder = new InputBuilder();
        DebugServer server = new DebugServer();
        server.start();

        IInput root = builder.createInputs();
        State.initialize();
        State state = State.getInstance();
        root.init(state);


        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {


//                telemetry.addData("Delta X1:  ", state.getValue("delta_left_ticks"));
//                telemetry.addData("Delta X2: ", state.getValue("delta_right_ticks"));
//                telemetry.addData("Delta Y: ", state.getValue("delta_back_ticks"));

            telemetry.addData("Raw X1:  ", hwManager.getX1Encoder().getCurrentPosition());
            telemetry.addData("Raw X2: ", hwManager.getX2Encoder().getCurrentPosition());
            telemetry.addData("Raw Y: ", hwManager.getYEncoder().getCurrentPosition());
            telemetry.update();
        }
    }
}
