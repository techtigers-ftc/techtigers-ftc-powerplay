package org.firstinspires.ftc.teamcode.autoOp;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad2;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.autoOp.actions.Action;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.IInput;

public class BaseOp {
    private Action[] actions;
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

    public BaseOp(Action[] actions) {
        this.actions = actions;
    }

    /**
     * Runs the OpMode with the given actions
     * @throws StatePropertyNotFoundException
     */
    public void run() throws StatePropertyNotFoundException {
        for (Action a : this.actions) {
            while(!a.ended()) {
                a.setStateValues(state);
                this.rootInput.update(state);
                this.maestro.process(state);
            }
        }
    }
}
