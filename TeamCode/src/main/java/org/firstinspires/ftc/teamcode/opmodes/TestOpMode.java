package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.LocalizerInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.logging.TelemetryWriter;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

@Autonomous(name = "TestOpMode", group = "test")
public class TestOpMode extends BaseOpMode {

    @Override
    protected IHardwareManager createHardwareManager() {
        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        return HardwareManager.getInstance();
    }

    @Override
    protected IInput configInputs() {
        TelemetryWriter.setTelemetry(telemetry);
        IStep[] steps;
        try {
            steps = new IStep[] {new P2PDriveStep(10, 0, 25, 0)};
        } catch (InvalidMotionProfileCalculationException e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        IInput layer1 = new InputSet(new IInput[]{
                new TimeInput(),
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST)});
        IInput layer2 = new InputSet(new IInput[]{new LocalizerInput(30.525, 6.904)
                .captureVelocity(StateKeys.ROBOT_VELOCITY_X, StateKeys.ROBOT_VELOCITY_Y)
                .captureAcceleration(StateKeys.ROBOT_ACCELERATION_X, StateKeys.ROBOT_ACCELERATION_Y)});
        IInput layer3 = new InputSet(new IInput[]{new AutoOpInput(steps)});
        return new InputSet(new IInput[]{layer1, layer2, layer3});
//        return new InputSet(new IInput[]{layer1});

//        return new InputSet(new IInput[]{});
    }

    @Override
    protected ISubsystem configSubsystems () {
        return new SubsystemSet(new Subsystem[]{new Subsystem(new DriverSubprocessor(), new IOutput[]{new MecanumDriverOutput()})});
//            return new SubsystemSet(new Subsystem[]{});
    }
}
