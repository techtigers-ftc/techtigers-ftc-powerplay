package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Maestro;
import org.firstinspires.ftc.teamcode.outputs.ServoTestManipulator;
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
    public void runOpMode() { // add throws InstructionPropertyNotFoundException
        // Reset singletons
        HardwareManager.reset();
        State.reset();


        HardwareManager hwManager =  HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        // Initialize HardwareManager
        HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        hwManager.resetEncoders();

        // Initialize State
        State state = State.getInstance();

        // Initialize Debug server
        DebugServer server = new DebugServer(state);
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
        SlidesManipulator slidesManipulator = new SlidesManipulator(hwManager.getLeftVerticalSlide(), hwManager.getRightVerticalSlide());

        ServoTestManipulator servoTestManipulator = new ServoTestManipulator(hwManager.getLeftHorizontalSlide(), hwManager.getLeftHorizontalSlide(), hwManager.getTestServo(), state);

        // Set Outputs in Maestro
        maestro.setDriver(driver);
        maestro.setSlidesManipulator(slidesManipulator);
        maestro.setIntake(servoTestManipulator);

        waitForStart();

        while (opModeIsActive()) {
            try {
                root.update(state);
                maestro.process();

                telemetry.addData("RobotX: ", state.getValue(StateKeys.ROBOT_X));
                telemetry.addData("RobotY: ", state.getValue(StateKeys.ROBOT_Y));
                telemetry.addData("RobotHeading: ", state.getValue(StateKeys.ROBOT_HEADING)*180/Math.PI);

                telemetry.addData("Raw X1:  ", hwManager.getX1Encoder().getCurrentPosition());
                telemetry.addData("Raw X2: ", hwManager.getX2Encoder().getCurrentPosition());
                telemetry.addData("Raw Y: ", hwManager.getYEncoder().getCurrentPosition());

                telemetry.update();

            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
                throw new IllegalArgumentException("Opmode values invalid");
            }
        }
    }
}