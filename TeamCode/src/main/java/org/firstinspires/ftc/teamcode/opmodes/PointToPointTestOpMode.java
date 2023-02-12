package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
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

@Autonomous(name = "PointToPointTestOpMode", group = "test")
public class PointToPointTestOpMode extends BaseOpMode {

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
//            new ImuTurnStep(new Pid(1, 0, 0), 30, 2)
            steps = new IStep[] {new P2PDriveStep(5, 0, 120)};
        } catch (ProfileCalculationException e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        IInput layer1 = new InputSet(new IInput[]{
                new TimeInput(),
                new ImuInput(),
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST)});
        IInput layer2 = new InputSet(new IInput[]{new DeadwheelLocalizer(30.525, 6.904, 0, 0, 0)});
        IInput layer3 = new InputSet(new IInput[]{new AutoOpInput(steps)});
        return new InputSet(new IInput[]{layer1, layer2, layer3});
    }

    @Override
    protected ISubsystem configSubsystems () {
        return new SubsystemSet(new Subsystem[]{new Subsystem(new DriverSubprocessor(), new IOutput[]{new MecanumDriverOutput()})});
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {}
}