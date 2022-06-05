package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;


@TeleOp(name="SANDBOX", group="SANDBOX")
public class Sandbox extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        InputBuilder builder = new InputBuilder();
        builder.createInputs();
        ElapsedTime time = new ElapsedTime();

        DcMotor motor = hardwareMap.get(DcMotor.class, "0");
        motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();

        while(opModeIsActive()){
            telemetry.addData("Time Elapsed: ", time.milliseconds());
            telemetry.addData("Ticks (im prob right)", motor.getCurrentPosition());
            telemetry.update();
        }
    }
}
