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
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IKStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;

@Autonomous(name = "Inverse Kinematics Auto", group = "TEST")
public class IKAutoTestOpmode extends BaseOpMode {
    @Override
    protected IHardwareManager createHardwareManager() {
        return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
    }

    @Override
    protected IInput configInputs() {
        IStep[] steps;
        steps = new IStep[] {
                new IKStep(35, -35, 10, 3)
        };

        IInput layer1 = new InputSet(new IInput[]{
                new TimeInput(),
//                new VuforiaLocalizer("left")
        });
        IInput layer2 = new InputSet(new IInput[]{new AutoOpInput(steps)});
        return new InputSet(new IInput[]{layer1, layer2});
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new Subsystem(new ArmSubprocessor(), new IOutput[]{
                new ArmOutput(),
                new SlidesManipulatorOutput("vertical")
        });
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
    }
}
