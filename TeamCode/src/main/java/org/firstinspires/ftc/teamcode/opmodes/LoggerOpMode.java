package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import java.io.IOException;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;
import org.tinylog.Logger;


@TeleOp(name="Logger", group="Logger")
public class LoggerOpMode extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.initialize(hardwareMap, telemetry);
        HardwareManager hwManager = HardwareManager.getInstance();
//        InputBuilder builder = new InputBuilder();
        DebugServer server = new DebugServer();

//        IInput root = builder.createInputs();
        State state = new State();

        ElapsedTime time = new ElapsedTime();

        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();
//        root.init(state);
        try {
            server.start();
        } catch (IOException e) {
            e.printStackTrace();
        }

        while(opModeIsActive()){
//            try {
//                root.update(state);
//            } catch (StatePropertyNotFoundException e) {
//                e.printStackTrace();
//            }
            Logger.info("time: " + time.milliseconds());
            telemetry.addData("Time Elapsed: ", time.milliseconds());

            telemetry.update();
        }
    }
}
