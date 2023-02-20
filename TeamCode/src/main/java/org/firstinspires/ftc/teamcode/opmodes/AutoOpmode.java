package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.outputs.SwivelCameraOutput;
import org.firstinspires.ftc.teamcode.subprocesses.SwivelCameraSubprocessor;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.SwivelCameraTargetingInput;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

@Autonomous(name = "Auto Opmode", group = "TEST")
@Disabled
public class AutoOpmode extends DefaultOpmode {
    private SleeveDetection sleeveDetection;
    private SerialStep coneDrop(double dropHeight) {
        return new SerialStep(new IStep[] {
                new IKStep(121, 46.5, 15, 1.5),
                new IKStep(121, 66.5, dropHeight, 0.5),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.5),
                new IKStep(121, 66.5, 30, 0.5),
                new IKStep(153, -13, 87, 1.5),
                new ActionStep(StateKeys.ARM_CLAW, 0, 0.5),
        });
    }

    @Override
    protected IInput configInputs() {
        sleeveDetection = new SleeveDetection();
        IInput  baseInputs = super.configInputs();
        IStep[] steps;
        steps = new IStep[] {
                new NoOpStep(0.1),
//                new NoOpStep(5),
                new ActionStep(StateKeys.ARM_CLAW, 1, 1),
                new IKStep(153, -13, 85, 1.5),
                new ActionStep(StateKeys.ARM_CLAW, 0, 0.2),
//                new IKStep(141, 21, 15, 0.5),
                coneDrop(4),
                coneDrop(2),
                coneDrop(-6),
                coneDrop(-10),

        };

        IInput layer2 = new InputSet(new IInput[]{new AutoOpInput(steps), new CameraInput(sleeveDetection, StateKeys.CONE_POSITION)});
        return new InputSet(new IInput[]{baseInputs, layer2});
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
    }
    @Override
    protected ISubsystem configSubsystems() {
        ISubsystem baseSubsystem = super.configSubsystems();

        return new SubsystemSet(new ISubsystem[]{
                baseSubsystem,
                new Subsystem(new SwivelCameraSubprocessor(), new IOutput[]{
                        new SwivelCameraOutput(),
                })
        });
    }
}
