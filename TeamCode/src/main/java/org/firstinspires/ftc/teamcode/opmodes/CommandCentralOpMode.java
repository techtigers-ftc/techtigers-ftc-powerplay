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

/**
 * This is the base OpMode that will run
 */
@TeleOp(name = "Command Central", group = "Test")
public class CommandCentralOpMode extends LinearOpMode {

    @Override
    public void runOpMode() { // add throws InstructionPropertyNotFoundException
        // Reset singletons
        HardwareManager.reset();

        HardwareManager hwManager =  HardwareManager.initialize(
                hardwareMap,
                telemetry,
                gamepad1,
                gamepad2,
                "default"
        );

        // Initialize HardwareManager
        hwManager.resetEncoders();

        // Initialize State
        State state = new State();

        // Initialize Debug server
        DebugServer server = new DebugServer(state);
        server.start();

        // Initialize InputBuilder and root InputSet
        InputBuilder builder = new InputBuilder();
        IInput rootInput = builder.createInputs();
        rootInput.init(state);

        // Initialize Maestro
        Maestro maestro = new Maestro(hwManager);

        waitForStart();

        while (opModeIsActive()) {
            try {
                rootInput.update(state);
                maestro.process(state);

                telemetry.addData("Rotation", hwManager.getRotationServo().getPosition());
                telemetry.addData("Base", hwManager.getLeftBaseServo().getPosition());
                telemetry.addData("Joint", hwManager.getJointServo().getPosition());
                telemetry.addData("Claw", hwManager.getClawServo().getPosition());
                telemetry.addData("Vertical Slide Pos", hwManager.getLeftVerticalSlide().getCurrentPosition());
                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Error reading state property: " + e.getMessage());
            }
        }
    }
}