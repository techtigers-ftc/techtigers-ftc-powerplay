package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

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
    protected abstract IInput createInputs();

    /**
     * Get whether a debug server should be running
     * @return A boolean representing whether a debug server should be running
     */
    protected abstract Boolean isUsingDebug();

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
        System.out.println("HW initizlied");
        // Initialize HardwareManager
        hwManager.resetEncoders();

        // Initialize State
        State state = new State();

        // Initialize Debug server
        if (this.isUsingDebug()) {
            DebugServer server = new DebugServer(state);
            server.start();
        }

        // Initialize InputBuilder and root InputSet
        IInput rootInput = this.createInputs();
        rootInput.init(state);
        System.out.println("inputs initialied");

        // Initialize Maestro
        Maestro maestro = new Maestro(hwManager);

        waitForStart();

        System.out.println("WE ARE STARTED");

        double lastTime = 0;
        while (opModeIsActive()) {
            try {
                rootInput.update(state);
                maestro.process(state);

                double delta = state.getValue(StateKeys.TIME) - lastTime;
                lastTime = state.getValue(StateKeys.TIME);

                telemetry.addData("Left Servo Pos", hwManager.getLeftBaseServo().getPosition());
                telemetry.addData("Right Servo Pos", hwManager.getRightBaseServo().getPosition());
                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Error reading state property: " + e.getMessage());
            }
        }
    }
}