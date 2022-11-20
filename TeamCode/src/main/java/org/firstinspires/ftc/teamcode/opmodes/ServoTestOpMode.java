package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;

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

        InputSet rootInput = new InputSet(new IInput[]{
                new ManipulatorGamepadInput(),
                new TimeInput()
        });
        rootInput.init(state);

        // Initialize Maestro
        Maestro maestro = null;
        maestro = new Maestro(hwManager);

        waitForStart();

        while (opModeIsActive()) {
            try {
                rootInput.update(state);
            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("BREAK");
            }
            maestro.process(state);

            telemetry.update();

        }
    }
}