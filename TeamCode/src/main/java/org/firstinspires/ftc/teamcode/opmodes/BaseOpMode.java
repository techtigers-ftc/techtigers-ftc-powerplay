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
    String sideConfig;
    IStep[] steps = new IStep[] {};

    /**
     * Sets which side the opmode is running
     * @return A string to pick which side (left or right)
     */
    protected abstract String getSide();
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
     * Override to initialize the camera in the Auto Op
     */
    protected void initializeCamera() {
    }

    /**
     * Override to close the camera object if one has been initialized.
     */
    protected void cleanupCamera() {
    }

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

        // Initialize HardwareManager
        hwManager.resetEncoders();
        telemetry.addLine("Started Stream");

        // Initialize State
        State state = new State();

        // Initialize Debug server
        if (this.isUsingDebug()) {
            DebugServer server = new DebugServer(state);
            server.start();
        }

        // Initialize InputBuilder and root InputSet
        IInput rootInput = this.createInputs(getSide());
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

                telemetry.addData("Rotation", hwManager.getRotationServo().getPosition());
                telemetry.addData("Left Base", hwManager.getLeftBaseServo().getPosition());
                telemetry.addData("Right Base", hwManager.getRightBaseServo().getPosition());
                telemetry.addData("Joint", hwManager.getJointServo().getPosition());
                telemetry.addData("Claw", hwManager.getClawServo().getPosition());
                telemetry.addData("Vertical Slide Pos", hwManager.getLeftVerticalSlide().getCurrentPosition());
                telemetry.addData("Intake Slide Pos", hwManager.getLeftHorizontalSlide().getCurrentPosition());
                telemetry.addData("Cone Pos", state.getValue(StateKeys.CONE_POSITION));
                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Error reading state property: " + e.getMessage());
            }
        }

        this.cleanupCamera();
    }
}