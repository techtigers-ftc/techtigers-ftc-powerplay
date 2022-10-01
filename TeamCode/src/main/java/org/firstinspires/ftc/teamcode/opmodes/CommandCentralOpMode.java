package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulator;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;

/**
 * This is the base OpMode that will run
 */
@TeleOp(name = "Command Central", group = "Govind bad")
public class CommandCentralOpMode extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Initialize HardwareManager
        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        HardwareManager hwManager = HardwareManager.getInstance();

        // Initialize State
        State.initialize();
        State state = State.getInstance();

        // Initialize Debug server
        DebugServer server = new DebugServer();
        server.start();

        // Initialize InputBuilder and root InputSet
        InputBuilder builder = new InputBuilder();
        IInput root = builder.createInputs();
        root.init(state);

        // Initialize Maestro
        Maestro maestro = new Maestro(state);

        // Initialize Outputs
        MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());
        SlidesManipulator slidesManipulator = new SlidesManipulator(hwManager.getLeftSlide(), hwManager.getRightSlide());

        // Set Outputs in Maestro
        maestro.setDriver(driver);
        maestro.setSlidesManipulator(slidesManipulator);

        waitForStart();

        while (opModeIsActive()) {
            try {
                root.update(state);
                maestro.process();

                telemetry.addData("Drive Power X", state.getValue(StateKeys.DRIVE_POWER_X));
                telemetry.addData("Drive Power Y", state.getValue(StateKeys.DRIVE_POWER_Y));
                telemetry.addData("Turn Power", state.getValue(StateKeys.TURN_POWER));

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Opmode values invalid");
            }
        }
    }
}