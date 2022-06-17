package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;


@TeleOp(name="SANDBOX", group="SANDBOX")
public class Sandbox extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        InputBuilder builder = new InputBuilder();

        IInput root = builder.createInputs();
        State state = new State();

        ElapsedTime time = new ElapsedTime();

        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();

        while(opModeIsActive()){
            try {
                root.update(state);
            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }
            telemetry.addData("Time Elapsed: ", time.milliseconds());
            telemetry.update();
        }
    }
}
