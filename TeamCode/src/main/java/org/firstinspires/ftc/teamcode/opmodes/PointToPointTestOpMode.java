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
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;
import team.techtigers.ftc.core.utils.Pid;

@Autonomous(name = "PointToPointTestOpMode", group = "test")
public class PointToPointTestOpMode extends DefaultOpmode {
    private static final Pid[] LONG_X_PID = new Pid[] {new Pid(0.02, 0.000003, 0), new Pid(0.2, 0, 0)};
    private static final Pid[] SHORT_Y_PID = new Pid[] {new Pid(0.02, 0, 0), new Pid(0.5, 0, 0)};

    @Override
    protected IInput configInputs() {
        IStep[] steps;

        try {
            steps = new IStep[] {
                    new NoOpStep(0.1),
                    new P2PDriveStep(4, 0, 122, 0, 0),
                    new P2PDriveStep(5, 122, 122, 0, -22.5)
            };
        } catch (ProfileCalculationException e) {
            throw new IllegalArgumentException(e.getMessage());
        }

        IInput layer1 = super.configInputs();
        IInput layer2 = new InputSet(new IInput[]{new AutoOpInput(steps)});
        return new InputSet(new IInput[]{layer1, layer2});
    }
}