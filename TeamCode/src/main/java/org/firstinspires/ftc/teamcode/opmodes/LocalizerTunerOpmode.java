package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.outputs.SwivelCameraOutput;
import org.firstinspires.ftc.teamcode.subprocesses.SwivelCameraSubprocessor;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.SwivelCameraTargetingInput;
import team.techtigers.ftc.core.inputs.VuforiaLocalizer;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "LocalizerTunerOpmode", group = "Test")
@Disabled
public class LocalizerTunerOpmode extends DefaultOpmode {
    @Override
    protected IInput configInputs() {
        return new InputSet(new IInput[]{
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
                new DeadwheelLocalizer(30.525, 6.904, 0, 0, 0),
        });

    }
}