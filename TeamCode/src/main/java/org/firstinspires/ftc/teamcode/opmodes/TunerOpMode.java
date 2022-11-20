package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.ArticulationProfileBuilderException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;


@TeleOp(name = "PID Tuner", group = "Test")
public class TunerOpMode extends LinearOpMode {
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
        Maestro maestro = null;
        try {
            maestro = new Maestro(hwManager);
        } catch (ArticulationProfileBuilderException e) {
            e.printStackTrace();
        }

        waitForStart();

        double lastTime = 0;
        while (opModeIsActive()) {
            try {
                rootInput.update(state);
                maestro.process(state);

                double delta = lastTime - state.getValue(StateKeys.TIME);
                lastTime = state.getValue(StateKeys.TIME);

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
