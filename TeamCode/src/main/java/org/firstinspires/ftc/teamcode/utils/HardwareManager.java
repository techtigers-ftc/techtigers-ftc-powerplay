package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;

import team.techtigers.ftc.core.State;


/**
 * Is a manager for all of our physical devices that we connect to the robot
 */

public class HardwareManager {
    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;
    private DcMotor spinnerMotor;
    private DcMotor intakeMotor;

    private Servo leftArm;
    private Servo rightArm;
    private Servo cage;
    private Servo intake;
    private Telemetry telemetry;
    private WebcamName cameraName;
    private DistanceSensor color;
    private State state;

    private DcMotor rightEncoder;
    private DcMotor leftEncoder;
    private DcMotor backEncoder;

    private static HardwareManager instance;

    public HardwareManager() {
    }

    /**
     * Initializes hardware
     *
     * @param hardwareMap The Hardware map to the robot's ports
     * @param telemetry   The telemetry for debugging
     */

    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry) {
        this.leftFront = hardwareMap.get(DcMotor.class, "left_front");
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        this.leftBack = hardwareMap.get(DcMotor.class, "left_back");
        leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        this.rightFront = hardwareMap.get(DcMotor.class, "right_front");
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        this.rightBack = hardwareMap.get(DcMotor.class, "right_back");
        rightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        this.spinnerMotor = hardwareMap.get(DcMotor.class, "spinner");
        this.intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");

        this.leftArm = hardwareMap.get(Servo.class, "left_arm");
        this.rightArm = hardwareMap.get(Servo.class, "right_arm");
        this.cage = hardwareMap.get(Servo.class, "cage");
        this.intake = hardwareMap.get(Servo.class, "intake_servo");

        this.color = hardwareMap.get(DistanceSensor.class, "color");

        this.leftEncoder = hardwareMap.get(DcMotor.class, "left_encoder");
        this.rightEncoder = hardwareMap.get(DcMotor.class, "right_encoder");
        this.backEncoder = hardwareMap.get(DcMotor.class, "back_encoder");


        this.telemetry = telemetry;

        this.leftFront.setDirection(DcMotor.Direction.REVERSE);
        this.leftBack.setDirection(DcMotor.Direction.REVERSE);
        this.rightFront.setDirection(DcMotor.Direction.FORWARD);
        this.rightBack.setDirection(DcMotor.Direction.FORWARD);


        this.leftArm.setDirection(Servo.Direction.FORWARD);
        this.rightArm.setDirection(Servo.Direction.REVERSE);

        this.cage.setDirection(Servo.Direction.REVERSE);

        this.intake.setDirection(Servo.Direction.REVERSE);

        this.cameraName = hardwareMap.get(WebcamName.class, "cam");

        this.state = new State();
    }

    public static void initialize(HardwareMap hardwareMap, Telemetry telemetry) {
//        if (instance == null) {
        instance = new HardwareManager(hardwareMap, telemetry);
//        }
    }

    public static HardwareManager getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Hardware Manager has not been initialized");
        }
        return instance;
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

    public DcMotor getSpinnerMotor() {
        return spinnerMotor;
    }

    public DcMotor getIntakeMotor() {
        return intakeMotor;
    }

    public Servo getLeftArm() {
        return leftArm;
    }

    public Servo getRightArm() {
        return rightArm;
    }

    public Servo getCage() {
        return cage;
    }

    public Servo getIntake() {
        return intake;
    }

    public Telemetry getTelemetry() {
        return telemetry;
    }

    public WebcamName getWebcamName() {
        return cameraName;
    }


    public State getState() {
        return state;
    }

    public DcMotor getRightEncoder() {
        return rightEncoder;
    }

    public DcMotor getLeftEncoder() {
        return leftEncoder;
    }

    public DcMotor getBackEncoder() {
        return backEncoder;
    }
}