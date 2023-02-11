package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.SwivelServoTestGamepadInput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SwivelCameraOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.SwivelCameraSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.inputs.VuforiaLocalizer;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Test Opmode with default inputs and subprocessors for the entire robot
 */
@TeleOp(name = "if this doesnt work vamshi uncles gonna smack me so plz work Opmode", group = "Test")
public class RightCamTestOpmode extends BaseOpMode {
    @Override
    protected IHardwareManager createHardwareManager() {
        try {
            return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        } catch (Exception e) {
            throw new IllegalArgumentException("HARDWAREMANAGER EXCEPTION");
        }
    }

    @Override
    protected IInput configInputs() {
//        return InputBuilder.createInputs("left");
        return new InputSet(new IInput[]{
                new TimeInput(),
                new DriverGamepadInput(),
                new ImuInput(),
//                new EncoderInput(StateKeys.DELTA_BACK_DIST),
//                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
//                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
//                new DeadwheelLocalizer(30.525, 6.904),
                new SwivelServoTestGamepadInput(),
                new VuforiaLocalizer("right"),
//                new VuforiaLocalizer("right"),
                new CombinedLocalizer(0,0,0),
//                new SwivelCameraTargetingInput()
        });
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
//                new Subsystem(new ArmSubprocessor(), new IOutput[]{
//                        new ArmOutput(),
//                        new SlidesManipulatorOutput("vertical")
//                }),
//
//                new Subsystem(new IntakeSubprocessor(), new IOutput[]{
//                        new IntakeOutput(),
//                        new SlidesManipulatorOutput("horizontal")
//                }),

                new Subsystem(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),

                new Subsystem(new SwivelCameraSubprocessor(), new IOutput[]{
                        new SwivelCameraOutput(),
                })
        });
    }
}