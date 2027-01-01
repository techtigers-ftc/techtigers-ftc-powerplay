package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.cv.ColorTunerPipeline;
import org.firstinspires.ftc.teamcode.cv.ConeAlignmentPipeline;
import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.opmodes.steps.ConeStripAlignmentStep;
import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;
import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "SleeveTuningOpmode", group = "Test")
@Disabled
public class SleeveTuningOpmode extends BaseOpMode {
    @Override
    protected IHardwareManager createHardwareManager() {
        return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
    }

    @Override
    protected IInput configInputs() {

        SleeveDetection pipeline = new SleeveDetection();
        IInput[] level1 = new IInput[]{
                new TimeInput(),
                new CameraInput(pipeline, StateKeys.ROBOT_X)
        };
        return new InputSet(level1);
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{

        });
    }

    /**
     * Sets any logs needed in code
     */
    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
//        telemetry.addData("Hue: ", state.getValue(StateKeys.TEST_HUE));
//        telemetry.addData("Sat", state.getValue(StateKeys.TEST_SATURATION));
//        telemetry.addData("Val: ", state.getValue(StateKeys.TEST_VALUE));
    }
}