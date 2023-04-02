package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.checkerframework.checker.units.qual.A;
import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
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

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

@TeleOp(name = "TestOpMode", group = "TEST")
public class TestOpmode extends DefaultOpmode {
    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
//        super.setLogs();
        telemetry.addData("Left Encoder Ticks", HardwareManager.getInstance().getRightBack().getCurrentPosition());
        telemetry.addData("Right Encoder Ticks", HardwareManager.getInstance().getLeftFront().getCurrentPosition());
        telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition() * 0.00134223318 * 1.0279);
//        telemetry.addData("Vertical Slide ticks", HardwareManager.getInstance().getRightVerticalSlide().getCurrentPosition());
//        telemetry.addData("Intake Claw Pos", HardwareManager.getInstance().getIntakeClaw().getPosition());
//        telemetry.addData("Left Intake Pos", HardwareManager.getInstance().getLeftIntakeServo().getPosition());
//        telemetry.addData("Right Intake Pos", HardwareManager.getInstance().getRightIntakeServo().getPosition());
    }

    @Override
    protected IInput configInputs() {
        return new InputSet(new IInput[]{
                new TimeInput(),
                new DriverGamepadInput(),
//                new ManipulatorGamepadInput("blue"),
        });
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
//                new Subsystem<DriveInstructions>(new DriverSubprocessor(), new IOutput[]{
//                        new MecanumDriverOutput(),
//                }),
                new Subsystem<IntakeInstructions>(new IntakeSubprocessor(), new IOutput[]{
//                        new SlidesManipulatorOutput("horizontal"),
                        new IntakeOutput(),
                }),
//                new Subsystem<ArmInstructions>(new ArmSubprocessor(), new IOutput[]{
//                        new SlidesManipulatorOutput("vertical"),
////                        new ArmOutput(),
//                }),
        });
    }
}
