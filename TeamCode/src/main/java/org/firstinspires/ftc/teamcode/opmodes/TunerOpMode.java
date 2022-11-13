package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import java.io.IOException;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;

import org.tinylog.Logger;


@TeleOp(name = "Logger", group = "Logger")
public class TunerOpMode extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.reset();
        State.reset();

        double currentTime = 0;
        double lastTime = 0;

        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        HardwareManager hwManager = HardwareManager.getInstance();
        hwManager.resetEncoders();
        InputBuilder builder = new InputBuilder();


        IInput root = builder.createInputs();
        State state = State.getInstance();

        ElapsedTime time = new ElapsedTime();

        telemetry.addLine("Waiting For Start");
        telemetry.update();

        MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());

        root.init(state);

        DebugServer server = new DebugServer(state);
        server.start();

        Maestro maestro = new Maestro();
        maestro.initializeOutputs(hwManager);
        maestro.initializeSubsystems();

        state.setValue(StateKeys.DEBUG_SLIDE_KP, 0);
        state.setValue(StateKeys.DEBUG_SLIDE_KI, 0);
        state.setValue(StateKeys.DEBUG_SLIDE_KD, 0);
        state.setValue(StateKeys.DEBUG_SLIDE_PAUSE, 0);
        state.setValue(StateKeys.DEBUG_SLIDE_RUN, 0);

        waitForStart();
        while (opModeIsActive()) {
            try {
                maestro.process(state);
            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }
            currentTime = time.milliseconds();
            try {
                root.update(state);


            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }

            telemetry.addData("Time delta: ",currentTime - lastTime );
            try {
                telemetry.addData("PID",
                        "P:" + state.getValue(StateKeys.DEBUG_SLIDE_KP) +
                        " I:" +  state.getValue(StateKeys.DEBUG_SLIDE_KI)+
                        " D:" + state.getValue(StateKeys.DEBUG_SLIDE_KD));
                telemetry.addData("pause", state.getValue(StateKeys.DEBUG_SLIDE_PAUSE));
                telemetry.addData("run", state.getValue(StateKeys.DEBUG_SLIDE_RUN));

            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }
            lastTime = currentTime;
            telemetry.update();
        }
    }
}
