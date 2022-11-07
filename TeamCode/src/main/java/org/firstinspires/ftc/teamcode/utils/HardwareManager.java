package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;

import team.techtigers.ftc.core.State;

/**
 * This class stores instances of all the hardware on the robot
 */
public class HardwareManager {
    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;
    private DcMotor leftSlide;
    private DcMotor rightSlide;
    private Gamepad gamepad1;
    private Gamepad gamepad2;
    private Telemetry telemetry;
    private static HardwareManager instance;

    /**
     * Initialize motors in HardwareManager
     *
     * @param hardwareMap The map to the hardware on the robot
     * @param telemetry   The Telemetry object from the OpMode
     */
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry,
                            Gamepad gamepad1, Gamepad gamepad2) {
        leftFront = hardwareMap.get(DcMotor.class, "left_front");
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightFront = hardwareMap.get(DcMotor.class, "right_front");
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftBack = hardwareMap.get(DcMotor.class, "left_back");
        leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightBack = hardwareMap.get(DcMotor.class, "right_back");
        rightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftFront.setDirection(DcMotorSimple.Direction.FORWARD);
        leftBack.setDirection(DcMotorSimple.Direction.FORWARD);
        rightFront.setDirection(DcMotorSimple.Direction.REVERSE);
        rightBack.setDirection(DcMotorSimple.Direction.REVERSE);

        leftSlide = hardwareMap.get(DcMotor.class, "left_slide");
        rightSlide = hardwareMap.get(DcMotor.class, "right_slide");

        leftSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        this.telemetry = telemetry;

        this.gamepad1 = gamepad1;
        this.gamepad2 = gamepad2;
    }

    /**
     * Initialize hardware manager object
     *
     * @param hardwareMap The map to the hardware on the robot
     * @param telemetry   The Telemetry object from the OpMode
     * @param gamepad1   The gamepad 1 reference
     * @param gamepad2   The gamepad 2 reference
     * @return A new or already existing HardwareManager instance
     */
    public static HardwareManager initialize(HardwareMap hardwareMap, Telemetry telemetry,
                                  Gamepad gamepad1, Gamepad gamepad2) {
        if (instance == null) {
            instance = new HardwareManager(hardwareMap, telemetry, gamepad1, gamepad2);
        }
        return instance;
    }
    public static HardwareManager getInstance() {
        if (instance == null) {
            throw new IllegalArgumentException("No instance of Hardware Manager created");
        }
        return instance;
    }


    /**
     * Initialize hardware manager object
     *
     * @return A new or already existing HardwareManager instance
     */

    /**
     * Resets the instance. Used to prevent instances carrying over OpModes.
     */
    public static void reset() {
        instance = null;
    }

    public void resetEncoders() {
        leftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        rightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    /**
     * The following functions get their respective systems on the robot
     *
     * @return A reference to a system on the robot
     */
    public DcMotor getX1Encoder() {
        return leftFront;
    }

    public DcMotor getX2Encoder() {
        return rightFront;
    }

    public DcMotor getYEncoder() {
        return leftBack;
    }

    public DcMotor getLeftFront() {
        return leftFront;
    }

    public DcMotor getRightFront() {
        return rightFront;
    }

    public DcMotor getLeftBack() {
        return leftBack;
    }

    public DcMotor getRightBack() {
        return rightBack;
    }

    public DcMotor getLeftSlide() {
        return leftSlide;
    }

    public DcMotor getRightSlide() {
        return rightSlide;
    }

    public Gamepad getGamepad1() {
        return gamepad1;
    }

    public Gamepad getGamepad2() {
        return gamepad2;
    }
    public Telemetry getTelemetry() {
        return telemetry;
    }
}
