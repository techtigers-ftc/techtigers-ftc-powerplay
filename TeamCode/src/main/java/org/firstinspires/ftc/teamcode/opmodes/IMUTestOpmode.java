package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.logging.TelemetryWriter;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.ImuTurnStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;
import team.techtigers.ftc.core.utils.Pid;

@Autonomous(name = "IMUTestOpMode", group = "test")
public class IMUTestOpmode extends BaseOpMode {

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
            steps = new IStep[] {new ImuTurnStep(new Pid(1, 0, 0), 180, 2)};
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        IInput layer1 = new InputSet(new IInput[]{
                new TimeInput(),
                new ImuInput()
        });
        IInput layer2 = new InputSet(new IInput[]{new AutoOpInput(steps)});
        return new InputSet(new IInput[]{layer1, layer2});
    }

    @Override
    protected ISubsystem configSubsystems () {
        return new SubsystemSet(new Subsystem[]{new Subsystem(new DriverSubprocessor(), new IOutput[]{new MecanumDriverOutput()})});
    }
}
