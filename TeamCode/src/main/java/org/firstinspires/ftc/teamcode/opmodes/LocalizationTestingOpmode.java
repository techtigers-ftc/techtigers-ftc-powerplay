//package org.firstinspires.ftc.teamcode.opmodes;
//
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.utils.HardwareManager;
//import org.firstinspires.ftc.teamcode.utils.InputBuilder;
//import org.tinylog.Logger;
//
//import java.io.IOException;
//
//import team.techtigers.ftc.core.IInput;
//import team.techtigers.ftc.core.State;
//import team.techtigers.ftc.core.StatePropertyNotFoundException;
//import team.techtigers.ftc.core.debug.DebugServer;
//
//
//@TeleOp(name="LocalizationTestingOpmode", group="SANDBOX")
//public class LocalizationTestingOpmode extends LinearOpMode {
//    @Override
//    public void runOpMode() throws InterruptedException {
//        HardwareManager.initialize(hardwareMap, telemetry);
//        HardwareManager hwManager = HardwareManager.getInstance();
//        InputBuilder builder = new InputBuilder();
//        DebugServer server = new DebugServer();
//        try {
//            server.start();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        IInput root = builder.createInputs();
//        State state = new State();
//        root.init(state);
//
//
//        telemetry.addLine("Waiting For Start");
//        telemetry.update();
//
//        waitForStart();
//
//        while(opModeIsActive()){
//            try {
//                root.update(state);
//                Logger.info("X: " + state.getValue("RobotX"));
//                Logger.info("Y: " + state.getValue("RobotY"));
//                Logger.info("H: " + state.getValue("RobotHeading"));
//
//                telemetry.addData("RobotX: ", state.getValue("RobotX"));
//                telemetry.addData("RobotY: ", state.getValue("RobotY"));
//                telemetry.addData("RobotHeading: ", state.getValue("RobotHeading")*180/Math.PI);
//
//                telemetry.addData("Raw X1:  ", hwManager.getX1Encoder().getCurrentPosition());
//                telemetry.addData("Raw X2: ", hwManager.getX2Encoder().getCurrentPosition());
//                telemetry.addData("Raw Y: ", hwManager.getYEncoder().getCurrentPosition());
//            } catch (StatePropertyNotFoundException e) {
//                e.printStackTrace();
//            }
//            telemetry.update();
//        }
//    }
//}
