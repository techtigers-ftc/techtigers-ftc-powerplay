package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;
import org.openftc.easyopencv.OpenCvCameraRotation;

import java.util.concurrent.TimeoutException;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.opmodes.steps.IStep;

/**
 * This is the base OpMode that will run
 */

public abstract class BaseOpMode extends LinearOpMode {
    String hwManagerConfig;
    String inputBuilderConfig;
    IStep[] steps = new IStep[] {};

    /**
     * Get the hardware config that will be used
     * @return The hardware config
     */
    protected abstract String getHardwareConfig();

    /**
     * Get the inputs that will be used
     * @return The inputs
     */
    protected abstract IInput createInputs(String config);

    /**
     * Get whether a debug server should be running
     * @return A boolean representing whether a debug server should be running
     */
    protected abstract Boolean isUsingDebug();

    /**
     * Initialize the camera in the Auto Op
     */
    protected abstract void initializeCamera();

    @Override
    public void runOpMode() { // add throws InstructionPropertyNotFoundException
        // Reset singletons
        HardwareManager.reset();

        HardwareManager hwManager =  HardwareManager.initialize(
                hardwareMap,
                telemetry,
                gamepad1,
                gamepad2,
                this.getHardwareConfig()
        );
        this.initializeCamera();

        System.out.println("HW initialized");
        // Initialize HardwareManager
        hwManager.resetEncoders();

        hwManager.openCamera();
        telemetry.addLine("Opening camera");
        telemetry.update();

        try {
            hwManager.waitForCamera();
        } catch (TimeoutException e) {
            e.printStackTrace();
        }
        telemetry.addLine("Waiting for Cam Newton to be drafted");
        telemetry.update();


        hwManager.getCamera().startStreaming(640, 480, OpenCvCameraRotation.SIDEWAYS_LEFT);
        telemetry.addLine("Started Stream");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        // Initialize State
        State state = new State();

        // Initialize Debug server
        if (this.isUsingDebug()) {
            DebugServer server = new DebugServer(state);
            server.start();
        }

//        String color = null;
//
//        telemetry.addLine("CHOOSE COLOR YOU ARE ON");
//        telemetry.addLine("X for blue, B for red");
//        telemetry.update();
//
//        while (color == null) {
//            if (gamepad1.x || gamepad2.x) {
//                color = "blue";
//            } else if (gamepad1.b || gamepad2.b) {
//                color = "red";
//            }
//        }
//
//        String side = null;
//
//        telemetry.addLine("CHOOSE SIDE YOU ARE ON");
//        telemetry.addLine("Left D-Pad for left, Right D-Pad for right");
//        telemetry.update();
//
//        while (side == null) {
//            if (gamepad1.dpad_left || gamepad2.dpad_right) {
//                side = "left";
//            } else if (gamepad1.dpad_right || gamepad2.dpad_right) {
//                side = "right";
//            }
//        }

//        String config = String.join("_", new String[] {color, side});
        String config = "red_right";

        // Initialize InputBuilder and root InputSet
        IInput rootInput = this.createInputs(config);
        rootInput.init(state);
        System.out.println("Inputs initialized");

        // Initialize Maestro
        Maestro maestro = new Maestro(hwManager);

        telemetry.addLine("Press Play");
        telemetry.update();

        // Moving arm to start position

        hwManager.getClawServo().setPosition(0);
        hwManager.getRotationServo().setPosition(0.5);
        hwManager.getLeftBaseServo().setPosition(0.18);
        hwManager.getRightBaseServo().setPosition(0.18);
        hwManager.getJointServo().setPosition(0.125);

        waitForStart();

        System.out.println("WE ARE STARTED");

        double lastTime = 0;
        while (opModeIsActive()) {
            try {
                rootInput.update(state);
                maestro.process(state);

                double delta = state.getValue(StateKeys.TIME) - lastTime;
                lastTime = state.getValue(StateKeys.TIME);

//                telemetry.addData("Rotation", hwManager.getRotationServo().getPosition());
//                telemetry.addData("Left Base", hwManager.getLeftBaseServo().getPosition());
//                telemetry.addData("Right Base", hwManager.getRightBaseServo().getPosition());
//                telemetry.addData("Joint", hwManager.getJointServo().getPosition());
//                telemetry.addData("Claw", hwManager.getClawServo().getPosition());
//                telemetry.addData("Vertical Slide Pos", hwManager.getLeftVerticalSlide().getCurrentPosition());
//                telemetry.addData("Intake Slide Pos", hwManager.getLeftHorizontalSlide().getCurrentPosition());
                telemetry.addData("Cone Pos", state.getValue(StateKeys.CONE_POSITION));
                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Error reading state property: " + e.getMessage());
            }
        }
    }
}