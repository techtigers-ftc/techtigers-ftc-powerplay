package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;
import org.tinylog.Logger;

import java.io.IOException;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.AccelerationInput;
import team.techtigers.ftc.core.inputs.DriverInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.inputs.PlaybackState;
import team.techtigers.ftc.core.inputs.ReplayInput;
import team.techtigers.ftc.core.inputs.SpeedInput;
import team.techtigers.ftc.core.inputs.TimeInput;


@TeleOp(name = "LocalizationTestingOpmode", group = "SANDBOX")
public class LocalizationTestingOpmode extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.reset();
        State.reset();

        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        HardwareManager hwManager = HardwareManager.getInstance();
        hwManager.resetEncoders();

        DebugServer server = new DebugServer();
        server.start();


        InputBuilder builder = new InputBuilder();
        IInput root = builder.createInputs();
        State state = State.getInstance();
        root.init(state);

        MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());

        Maestro maestro = new Maestro(state);
        maestro.setDriver(driver);

        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            try {
                root.update(state);
                maestro.process();
                Logger.info("X: " + state.getValue(StateKeys.ROBOT_X));
                Logger.info("Y: " + state.getValue(StateKeys.ROBOT_Y));
                Logger.info("H: " + state.getValue(StateKeys.ROBOT_HEADING));

                telemetry.addData("RobotX: ", state.getValue(StateKeys.ROBOT_X));
                telemetry.addData("RobotY: ", state.getValue(StateKeys.ROBOT_Y));
                telemetry.addData("RobotHeading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180 / Math.PI);

                telemetry.addData("Raw X1:  ", hwManager.getX1Encoder().getCurrentPosition());
                telemetry.addData("Raw X2: ", hwManager.getX2Encoder().getCurrentPosition());
                telemetry.addData("Raw Y: ", hwManager.getYEncoder().getCurrentPosition());

                telemetry.update();
            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("telemetru bad");
            }
            telemetry.update();
        }
    }
}