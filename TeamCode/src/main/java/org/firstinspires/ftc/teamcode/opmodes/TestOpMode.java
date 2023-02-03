package org.firstinspires.ftc.teamcode.opmodes;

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
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

@TeleOp(name = "TestOpMode", group = "test")
public class TestOpMode extends BaseOpMode {

    @Override
    protected IHardwareManager createHardwareManager() {
        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        return HardwareManager.getInstance();
    }

    @Override
    protected IInput configInputs() {
        IStep[] steps = new IStep[]{};
        try {
            steps = new IStep[] {new P2PDriveStep(10, 30, 30, 0)};
        } catch (Exception e) {
            e.printStackTrace();
        }

        IInput layer1 = new InputSet(new IInput[]{new AutoOpInput(steps), new EncoderInput(StateKeys.DELTA_BACK_DIST), new EncoderInput(StateKeys.DELTA_RIGHT_DIST), new EncoderInput(StateKeys.DELTA_LEFT_DIST), new DriverGamepadInput()});
        IInput layer2 = new InputSet(new IInput[]{new LocalizerInput()});
        return new InputSet(new IInput[]{layer1, layer2});
//        return new InputSet(new IInput[]{});
    }

    @Override
    protected ISubsystem configSubsystems () {
        return new SubsystemSet(new Subsystem[]{new Subsystem(new DriverSubprocessor(), new IOutput[]{new MecanumDriverOutput()})});
//            return new SubsystemSet(new Subsystem[]{});
    }
}
