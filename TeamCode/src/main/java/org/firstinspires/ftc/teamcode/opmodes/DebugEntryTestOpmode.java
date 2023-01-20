package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.opmodes.steps.DrivePatternStep;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

public class DebugEntryTestOpmode extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        HardwareManager.reset();
        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        DrivePatternStep drivePatternStep = null;
        State state;

        waitForStart();
        while(opModeIsActive()){
        }
    }
}
