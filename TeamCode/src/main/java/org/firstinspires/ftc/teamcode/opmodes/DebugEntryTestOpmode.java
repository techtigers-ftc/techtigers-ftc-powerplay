package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.steps.DrivePatternStep;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;

@TeleOp
public class DebugEntryTestOpmode extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        HardwareManager.reset();
        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);

        DrivePatternStep drivePatternStep = new DrivePatternStep(StateKeys.DRIVE_PATTERN);
        State state = new State();
        drivePatternStep.init(state);



        waitForStart();
        while(true){
            try {
                if ((opModeIsActive() && state.getValue(StateKeys.OPMODE_RUN) == 1)) break;
            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }

            drivePatternStep.update(state);

    }
}
}
