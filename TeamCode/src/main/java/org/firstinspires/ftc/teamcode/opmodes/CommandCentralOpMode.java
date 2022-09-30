package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriver;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.IOutput;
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
    public void runOpMode() throws InterruptedException { // add throws InstructionPropertyNotFoundException
        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        HardwareManager hwManager = HardwareManager.getInstance();

        InputBuilder builder = new InputBuilder();
        State.initialize();
        State state = State.getInstance();

        IInput root = builder.createInputs();

        MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());

        root.init(state);
        DebugServer server = new DebugServer();
        server.start();

        Maestro maestro = new Maestro(state);
        maestro.setDriver(driver);

        waitForStart();

        while (opModeIsActive()) {
            try {
                root.update(state);
                maestro.parseState();

                telemetry.addData("Drive Power X", state.getValue(StateKeys.DRIVE_POWER_X));
                telemetry.addData("Drive Power Y", state.getValue(StateKeys.DRIVE_POWER_Y));
                telemetry.addData("Turn Power", state.getValue(StateKeys.TURN_POWER));

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Opmode values invalid");
            }
        }
    }
}