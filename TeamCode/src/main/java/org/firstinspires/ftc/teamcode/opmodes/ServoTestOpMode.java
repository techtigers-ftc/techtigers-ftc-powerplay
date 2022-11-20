package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.ArticulationProfileBuilderException;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.inputs.IInput;

/**
 * This is the base OpMode that will run
 */
@TeleOp(name = "Servo Test", group = "Test")
public class ServoTestOpMode extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Reset singletons
        HardwareManager.reset();

        HardwareManager hwManager =  HardwareManager.initialize(
                hardwareMap,
                telemetry,
                gamepad1,
                gamepad2,
                "servos"
        );

        // Initialize State
        State state = new State();

        // Initialize InputBuilder and root InputSet
        InputBuilder builder = new InputBuilder();
//        IInput rootInput = builder.createInputs();
//        rootInput.init(state);

        // Initialize Maestro
        Maestro maestro = null;
        try {
            maestro = new Maestro(hwManager);
        } catch (ArticulationProfileBuilderException e) {
            e.printStackTrace();
        }

        waitForStart();

        while (opModeIsActive()) {
            //                rootInput.update(state);
            maestro.process(state);

            telemetry.update();

        }
    }
}