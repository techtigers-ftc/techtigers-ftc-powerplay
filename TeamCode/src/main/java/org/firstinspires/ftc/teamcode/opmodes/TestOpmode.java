package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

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
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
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
        telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition());
//        telemetry.addData("Vertical Slide ticks", HardwareManager.getInstance().getRightVerticalSlide().getCurrentPosition());
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new ISubsystem[]{
                new Subsystem<DriveInstructions>(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),
        });
    }
}
