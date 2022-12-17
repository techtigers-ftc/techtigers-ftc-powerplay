package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraFactory;
import org.openftc.easyopencv.OpenCvInternalCamera;

import java.util.concurrent.TimeoutException;

/**
 * This class stores instances of all the hardware on the robot
 */
public class HardwareManager {
    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;
    private DcMotor leftHorizontalSlide;
    private DcMotor rightHorizontalSlide;
    private DcMotor leftVerticalSlide;
    private DcMotor rightVerticalSlide;
    private Servo rotationServo;
    private Servo leftBaseServo;
    private Servo rightBaseServo;
    private Servo jointServo;
    private Servo clawServo;
    private Gamepad gamepad1;
    private Gamepad gamepad2;
    private Telemetry telemetry;
    private OpenCvCamera camera;
    private boolean isCameraReady;
    private static HardwareManager instance;

    /**
     * Initialize motors in HardwareManager
     *
     * @param hardwareMap The map to the hardware on the robot
     * @param telemetry   The Telemetry object from the OpMode
     */
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry,
                            Gamepad gamepad1, Gamepad gamepad2, String config) {
        if (config.equals("default")) {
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

            leftHorizontalSlide = hardwareMap.get(DcMotor.class, "left_horizontal_slide");
            leftHorizontalSlide.setDirection(DcMotorSimple.Direction.REVERSE);
            rightHorizontalSlide = hardwareMap.get(DcMotor.class, "right_horizontal_slide");
            rightHorizontalSlide.setDirection(DcMotorSimple.Direction.FORWARD);

            leftHorizontalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightHorizontalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            leftVerticalSlide = hardwareMap.get(DcMotor.class, "left_vertical_slide");
            rightVerticalSlide = hardwareMap.get(DcMotor.class, "right_vertical_slide");

            leftVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            rotationServo = hardwareMap.get(Servo.class, "rotation");
            leftBaseServo = hardwareMap.get(Servo.class, "left_base");
            rightBaseServo = hardwareMap.get(Servo.class, "right_base");
            jointServo = hardwareMap.get(Servo.class, "joint");
            clawServo = hardwareMap.get(Servo.class, "claw");

//            leftBaseServo.setDirection(Servo.Direction.REVERSE);
//            jointServo.setDirection(Servo.Direction.REVERSE);
        } else if (config.equals("servos")) {
            rotationServo = hardwareMap.get(Servo.class, "rotation");
            leftBaseServo = hardwareMap.get(Servo.class, "left_base");
            rightBaseServo = hardwareMap.get(Servo.class, "right_base");
            jointServo = hardwareMap.get(Servo.class, "joint");
            clawServo = hardwareMap.get(Servo.class, "claw");
        }
        int cameraMonitorViewId = hardwareMap.appContext.getResources().getIdentifier("cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
        camera = OpenCvCameraFactory.getInstance().createWebcam(hardwareMap.get(WebcamName.class, "Camera"), cameraMonitorViewId);

        this.isCameraReady = false;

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
                                  Gamepad gamepad1, Gamepad gamepad2, String config) {
        if (instance == null) {
            instance = new HardwareManager(hardwareMap, telemetry, gamepad1, gamepad2, config);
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

        leftHorizontalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightHorizontalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftHorizontalSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightHorizontalSlide.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void openCamera() {
        this.camera.openCameraDeviceAsync(new OpenCvCamera.AsyncCameraOpenListener() {
            @Override
            public void onOpened() {
                telemetry.addLine("Cam Newton Opened");
                HardwareManager.getInstance().isCameraReady = true;
            }

            @Override
            public void onError(int errorCode) {
                telemetry.addLine("ERROR: Opening camera failed");
            }
        });
    }

    public void closeCamera() {
        this.camera.closeCameraDeviceAsync(() -> telemetry.addLine("Cam Newton Closed"));
    }

    public void waitForCamera() throws TimeoutException {
        for (int i = 0; i < 10; i++){
            if (isCameraReady) {
                return;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e){
                e.printStackTrace();
            }

        }
        throw new TimeoutException("Cam Newton Retired AKA Camera was not initialized");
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

    public DcMotor getLeftHorizontalSlide() {
        return leftHorizontalSlide;
    }

    public DcMotor getRightHorizontalSlide() {
        return rightHorizontalSlide;
    }

    public DcMotor getLeftVerticalSlide() {
        return leftVerticalSlide;
    }

    public DcMotor getRightVerticalSlide() { return rightVerticalSlide; }

    public Gamepad getGamepad1() {
        return gamepad1;
    }

    public Gamepad getGamepad2() {
        return gamepad2;
    }

    public Telemetry getTelemetry() {
        return telemetry;
    }

    public Servo getRotationServo() {
        return rotationServo;
    }

    public Servo getLeftBaseServo() {
        return leftBaseServo;
    }

    public Servo getRightBaseServo() {
        return rightBaseServo;
    }

    public Servo getJointServo() {
        return jointServo;
    }

    public Servo getClawServo() {
        return clawServo;
    }

    public OpenCvCamera getCamera() {
        return camera;
    }
}
