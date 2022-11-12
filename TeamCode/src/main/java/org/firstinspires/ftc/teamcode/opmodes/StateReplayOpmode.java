package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.tinylog.Logger;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.AccelerationInput;
import team.techtigers.ftc.core.inputs.DriverInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.LocalizerInput;
import team.techtigers.ftc.core.PlaybackState;
import team.techtigers.ftc.core.inputs.ReplayInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.VelocityInput;


@TeleOp(name = "StateReplayOpmode", group = "SANDBOX")
public class StateReplayOpmode extends LinearOpMode {
    @Override
    public void runOpMode() {
        HardwareManager.reset();
        State.reset();

        State state = State.getInstance();

        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        hwManager.resetEncoders();

        DebugServer server = new DebugServer(state);
        server.start();

        IInput x1Encoder = new EncoderInput(StateKeys.LEFT_ENCODER_POSITION, StateKeys.LEFT_ENCODER_VELOCITY, StateKeys.LEFT_ENCODER_ACCELERATION, hwManager.getX1Encoder(), 3, 8192);
        IInput x2Encoder = new EncoderInput(StateKeys.RIGHT_ENCODER_POSITION, StateKeys.RIGHT_ENCODER_VELOCITY, StateKeys.RIGHT_ENCODER_ACCELERATION, hwManager.getX2Encoder(), 3, 8192);
        IInput yEncoder = new EncoderInput(StateKeys.BACK_ENCODER_POSITION, StateKeys.BACK_ENCODER_VELOCITY, StateKeys.BACK_ENCODER_ACCELERATION, hwManager.getYEncoder(), 3, 8192);
        IInput localizer = new LocalizerInput(41, 6);
        IInput driverInput = new DriverInput(gamepad1);

        IInput time = new TimeInput();
        IInput speed = new VelocityInput();
        IInput acceleration = new AccelerationInput();


        IInput level1 = new InputSet(new IInput[]{x1Encoder, x2Encoder, yEncoder, time, driverInput});
        IInput level2 = new InputSet(new IInput[]{localizer});
        IInput level3 = new InputSet(new IInput[]{speed});
        IInput level4 = new InputSet(new IInput[]{acceleration});

        IInput level5 = new ReplayInput(new PlaybackState[]{
                new PlaybackState(2000).setValue(StateKeys.DRIVE_POWER_X, 0.3).setValue(StateKeys.DRIVE_POWER_Y, 0.3),
                new PlaybackState(1000).setValue(StateKeys.DRIVE_POWER_X, 0.0)
        });

        IInput root = new InputSet(new IInput[]{level1, level2, level3, level4, level5});

        MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());


        //InputBuilder builder = new InputBuilder();

        root.init(state);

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
                throw new IllegalArgumentException("Telemetry bad");
            }
            telemetry.update();
        }
    }
}