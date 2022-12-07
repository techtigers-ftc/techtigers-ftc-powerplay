package org.firstinspires.ftc.teamcode.autoOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import java.util.HashMap;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.motion.IServoAction;

public class BaseOpMode extends LinearOpMode {
    private IServoAction[] actions;
    private HardwareManager hwManager;
    private State state;
    private DebugServer server;
    private InputBuilder builder;
    private IInput rootInput;
    private Maestro maestro;

    /**
     * Initializes the class with State, HardwareManager, etc.
     * @param config The config
     */
    public void init(String config) {
        // Reset singletons
        HardwareManager.reset();

        this.hwManager =  HardwareManager.initialize(
                hardwareMap,
                telemetry,
                gamepad1,
                gamepad2,
                config
        );

        // Initialize HardwareManager
        this.hwManager.resetEncoders();

        // Initialize State
        this.state = new State();

        // Initialize Debug server
        this.server = new DebugServer(state);
        this.server.start();

        // Initialize InputBuilder and root InputSet
        this.builder = new InputBuilder();
        this.rootInput = this.builder.createInputs();
        rootInput.init(state);

        // Initialize Maestro
        this.maestro = new Maestro(hwManager);
    }

    public BaseOpMode(IServoAction[] actions) {
        this.actions = actions;
    }

    /**
     * Runs the OpMode with the given actions
     */
    public void runOpMode()  {
        HashMap<String, Double> outputPowers = new HashMap<>();
        while (opModeIsActive()) {
            for (IServoAction a : this.actions) {
                while (!a.ended()) {
                    try {
                        this.rootInput.update(state);
                        this.maestro.process(state);
                        a.update(state.getValue(StateKeys.TIME), outputPowers);
                    } catch (StatePropertyNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
