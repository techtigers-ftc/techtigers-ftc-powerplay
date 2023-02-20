package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.SwivelServoTestGamepadInput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SwivelCameraOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.SwivelCameraSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import java.util.ArrayList;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.SwivelCameraTargetingInput;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.VuforiaLocalizer;
import team.techtigers.ftc.core.opmodes.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IKStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "LocalizerOpmode", group = "Test")
@Disabled
public class LocalizerOpmode extends DefaultOpmode {

    @Override
    protected IInput configInputs() {
        IInput  baseInputs = super.configInputs();
        IInput layer2 = new InputSet(new IInput[]{
                new VuforiaLocalizer("left"),
                new SwivelCameraTargetingInput()
        });
        return new InputSet(new IInput[]{baseInputs, layer2});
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