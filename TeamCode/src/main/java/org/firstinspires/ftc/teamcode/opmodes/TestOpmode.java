package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.opmodes.steps.SlidesExtensionStep;
import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.DistanceSensorInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

@TeleOp(name = "TestOpMode", group = "TEST")
@Disabled
public class TestOpmode extends BaseOpMode {
    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
//        super.setLogs();
        telemetry.addData("Distance sensor", state.getValue(StateKeys.DISTANCE_SENSOR));
//        telemetry.addData("Right Encoder Ticks", HardwareManager.getInstance().getLeftFront().getCurrentPosition());
//        telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition() * 0.00134223318 * 1.0279);
//        telemetry.addData("Vertical Slide ticks", HardwareManager.getInstance().getRightVerticalSlide().getCurrentPosition());
//        telemetry.addData("Intake Claw Pos", HardwareManager.getInstance().getIntakeClaw().getPosition());
//        telemetry.addData("Left Intake Pos", HardwareManager.getInstance().getLeftIntakeServo().getPosition());
//        telemetry.addData("Right Intake Pos", HardwareManager.getInstance().getRightIntakeServo().getPosition());
    }

    @Override
    protected IHardwareManager createHardwareManager() {
        state.setValue(StateKeys.HORIZONTAL_SAFE_TOGGLE, 0);
        state.setValue(StateKeys.INTAKE_SERVO_POS, 0);
        return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);

    }

    @Override
    protected IInput configInputs() {

        InputSet l1 = new InputSet(new IInput[] {
                new DistanceSensorInput()
        });

        InputSet l2 = new InputSet(new IInput[] {
                new AutoOpInput(new IStep[]{new SlidesExtensionStep()})
        });

        return new InputSet(new IInput[]{
                l1, l2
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
