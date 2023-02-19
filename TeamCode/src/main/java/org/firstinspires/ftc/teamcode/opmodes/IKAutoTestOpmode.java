package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.VuforiaLocalizer;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.utils.Pid;

@Autonomous(name = "Inverse Kinematics Auto", group = "TEST")
public class IKAutoTestOpmode extends DefaultOpmode {
    private static final Pid[] LONG_X_PID = new Pid[] {new Pid(0.02, 0.000001, 1), new Pid(0, 0, 0), new Pid(-0.2, 0, 0)};
    private static final Pid[] SHORT_Y_PID = new Pid[] {new Pid(0.02, 0, 0), new Pid(0.08, 0.00001, 0), new Pid(-1, 0, 0)};

    private SerialStep coneDrop(double dropHeight) {
        return new SerialStep(new IStep[] {
                new NoOpStep(0.1),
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
        IInput  baseInputs = super.configInputs();
        IStep[] steps;
        try {
            steps = new IStep[] {
                    new NoOpStep(0.1),
                    new ActionStep(StateKeys.ARM_CLAW, 1, 1),
                    new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(121, 0, 0), LONG_X_PID),
                    new P2PDriveStep(1, new Pose2D(121, 0, 0), new Pose2D(121, 21, 0), SHORT_Y_PID),
                    new IKStep(153, -13, 85, 1.5),
                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.2),
                    coneDrop(4),
                    coneDrop(2),
                    coneDrop(-6),
                    coneDrop(-10),

            };
        } catch (ProfileCalculationException e) {
            throw new RuntimeException(e.getMessage());
        }

        IInput layer2 = new InputSet(new IInput[]{new AutoOpInput(steps)});
        return new InputSet(new IInput[]{baseInputs, layer2});
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
    }
}
