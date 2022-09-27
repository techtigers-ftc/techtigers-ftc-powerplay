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
@TeleOp(name="Command Central", group="Govind bad")
public class CommandCentralOpMode extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException { // add throws InstructionPropertyNotFoundException
        HardwareManager.reset();
        State.reset();

        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
        HardwareManager hwManager = HardwareManager.getInstance();
        hwManager.resetEncoders();

        State.initialize();
        State state = State.getInstance();

        InputBuilder builder = new InputBuilder();
        IInput root = builder.createInputs();

        MecanumDriver driver = new MecanumDriver(hwManager.getLeftFront(), hwManager.getLeftBack(),
                hwManager.getRightFront(), hwManager.getRightBack());

        root.init(state);
        DebugServer server = new DebugServer();
        server.start();

        Maestro maestro = new Maestro(state);
        maestro.setDriver(driver);

        waitForStart();

        while(opModeIsActive()){
            try {
                root.update(state);
                maestro.parseState();

                telemetry.addData("RobotX: ", state.getValue(StateKeys.ROBOT_X));
                telemetry.addData("RobotY: ", state.getValue(StateKeys.ROBOT_Y));
                telemetry.addData("RobotHeading: ", state.getValue(StateKeys.ROBOT_HEADING)*180/Math.PI);

                telemetry.addData("Raw X1:  ", hwManager.getX1Encoder().getCurrentPosition());
                telemetry.addData("Raw X2: ", hwManager.getX2Encoder().getCurrentPosition());
                telemetry.addData("Raw Y: ", hwManager.getYEncoder().getCurrentPosition());

                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                throw new IllegalArgumentException("Opmode values invalid");
            }
        }
    }
}