package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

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
        State.reset();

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
        State state = State.getInstance();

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

        ElapsedTime time = new ElapsedTime();
        double lastTime = time.milliseconds();
        while (opModeIsActive()) {
                double delta = lastTime - time.milliseconds();
                lastTime = time.milliseconds();
            try {
                rootInput.update(state);
                maestro.process(state);

                telemetry.addData("Update Frequency (ms)", Math.round(delta*1000.0)/1000.0);
                telemetry.addData("RobotX: ", state.getValue(StateKeys.ROBOT_X));
                telemetry.addData("RobotY: ", state.getValue(StateKeys.ROBOT_Y));
                telemetry.addData("RobotHeading: ", state.getValue(StateKeys.ROBOT_HEADING)*180/Math.PI);

                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Error reading state property: " + e.getMessage());
            }
        }
    }
}