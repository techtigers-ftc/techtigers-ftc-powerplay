package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.InputSet;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.Localizer;


@TeleOp(name="SANDBOX", group="SANDBOX")
public class Sandbox extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        InputBuilder builder = new InputBuilder();
        builder.createInputs();
        ElapsedTime time = new ElapsedTime();

        DcMotor leftBack = hardwareMap.get(DcMotor.class, "0");
        leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        DcMotor leftFront = hardwareMap.get(DcMotor.class, "1");
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        DcMotor rightBack = hardwareMap.get(DcMotor.class, "2");
        rightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        DcMotor rightFront = hardwareMap.get(DcMotor.class, "3");
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        DcMotor leftEncoder = leftBack;
        DcMotor rightEncoder = rightBack;
        DcMotor backEncoder = leftFront;

        IInput leftEncoderInput = new EncoderInput("delta_left_ticks", leftEncoder);
        IInput rightEncoderInput = new EncoderInput("delta_right_ticks", rightEncoder);
        IInput backEncoderInput = new EncoderInput("delta_back_ticks", backEncoder);

        IInput localizer = new Localizer();

        IInput inputSet = new InputSet(new IInput[]{
                leftEncoderInput,
                rightEncoderInput,
                backEncoderInput,
                localizer
        });

        State state = new State();

        inputSet.init(state);


        telemetry.addLine("Waiting For Start");
        telemetry.update();

        waitForStart();

        while(opModeIsActive()){
            try {
                inputSet.update(state);
                telemetry.addData("X", state.getValue("RobotX"));
                telemetry.addData("Y", state.getValue("RobotY"));
                telemetry.addData("Heading", state.getValue("RobotHeading"));
            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }
            telemetry.update();
        }
    }
}
