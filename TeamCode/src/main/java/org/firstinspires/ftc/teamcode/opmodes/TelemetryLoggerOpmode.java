package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.logging.TelemetryWriter;

@TeleOp
public class TelemetryLoggerOpmode extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        TelemetryWriter.setTelemetry(telemetry);
        TaggedLogger logger = Logger.tag("TELEMETRY");


        Logger.debug("Testing Logger");

        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
           Logger.debug("Testing logger during OpMode");
            telemetry.update();
        }
    }
}
