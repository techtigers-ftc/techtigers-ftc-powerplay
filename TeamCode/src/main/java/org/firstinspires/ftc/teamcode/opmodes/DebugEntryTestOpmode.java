package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.steps.DrivePatternStep;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.logging.TelemetryWriter;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@TeleOp
public class DebugEntryTestOpmode extends BaseOpMode {


    @Override
    protected IHardwareManager createHardwareManager() {
        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        return HardwareManager.getInstance();

    }

    @Override
    protected IInput configInputs() {

        return InputBuilder.createInputs("slide_test");
    }

    @Override
    protected ISubsystem configSubsystems() {
        return new SubsystemSet(new Subsystem[]{new Subsystem(new DriverSubprocessor(), new IOutput[]{new MecanumDriverOutput()})});
    }

    @Override
    public void runOpMode() {
        HardwareManager.reset();
        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);

        //DrivePatternStep drivePatternStep = new DrivePatternStep(StateKeys.DRIVE_PATTERN);
        State state = new State();
        //drivePatternStep.init(state);


        waitForStart();

        while (opModeIsActive()) {

//            try {
//                //if ((opModeIsActive() && state.getValue(StateKeys.OPMODE_RUN) == 1)) break;
//            } catch (StatePropertyNotFoundException e) {
//                e.printStackTrace();
//            }
            //drivePatternStep.update(state);
        }
    }
}
