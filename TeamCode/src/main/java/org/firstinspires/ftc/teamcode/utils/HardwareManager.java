package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.hardware.bosch.BNO055IMU;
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

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IUseHardware;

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
    private Servo leftIntakeServo;
    private Servo rightIntakeServo;
    private final Gamepad gamepad1;
    private final Gamepad gamepad2;
    private final Telemetry telemetry;
    private final OpenCvCamera camera;
    private boolean isCameraReady;
    private static HardwareManager instance;
    private BNO055IMU imu;
    private List<Hardware> requiredHardware;

    /**
     * Initialize motors in HardwareManager
     *
     * @param hardwareMap The map to the hardware on the robot
     * @param telemetry   The Telemetry object from the OpMode
     */
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry,
                            Gamepad gamepad1, Gamepad gamepad2,
                            IUseHardware[] hardwareUsers) {

        this.requiredHardware = new ArrayList<>();

        for (IUseHardware user : hardwareUsers) {
            for (Hardware hardware : user.getRequiredHardware()) {
                if (!requiredHardware.contains(hardware)) {
                    requiredHardware.add(hardware);
                }
            }

        }

        if (requiredHardware.contains(Hardware.DRIVE_MOTORS)) {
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
        }

        // Horizontal slides
        if (requiredHardware.contains(Hardware.HORIZONTAL_SLIDES)) {
            leftHorizontalSlide = hardwareMap.get(DcMotor.class, "left_horizontal_slide");
            leftHorizontalSlide.setDirection(DcMotorSimple.Direction.REVERSE);

            rightHorizontalSlide = hardwareMap.get(DcMotor.class, "right_horizontal_slide");
            rightHorizontalSlide.setDirection(DcMotorSimple.Direction.FORWARD);

            leftHorizontalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightHorizontalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            leftHorizontalSlide.setTargetPosition(0);
            rightHorizontalSlide.setTargetPosition(0);

            leftHorizontalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightHorizontalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        }

        // Vertical slides
        if (requiredHardware.contains(Hardware.VERTICAL_SLIDES)) {
            leftVerticalSlide = hardwareMap.get(DcMotor.class, "left_vertical_slide");
            leftVerticalSlide.setDirection(DcMotorSimple.Direction.FORWARD);

            rightVerticalSlide = hardwareMap.get(DcMotor.class, "right_vertical_slide");
            rightVerticalSlide.setDirection(DcMotorSimple.Direction.REVERSE);

            leftVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


            leftVerticalSlide.setTargetPosition(0);
            rightVerticalSlide.setTargetPosition(0);

            leftVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        }

        // Servos
        if (requiredHardware.contains(Hardware.ROTATION_SERVO)) {
            rotationServo = hardwareMap.get(Servo.class, "rotation");
            rotationServo.setDirection(Servo.Direction.REVERSE);

        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_1)) {
            leftBaseServo = hardwareMap.get(Servo.class, "left_base");
            leftBaseServo.setDirection(Servo.Direction.FORWARD);
        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_2)) {
            rightBaseServo = hardwareMap.get(Servo.class, "right_base");
            rightBaseServo.setDirection(Servo.Direction.REVERSE);
        }
        if (requiredHardware.contains(Hardware.JOIN_SERVO)) {
            jointServo = hardwareMap.get(Servo.class, "joint");
            jointServo.setDirection(Servo.Direction.REVERSE);
        }
        if (requiredHardware.contains(Hardware.CLAW_SERVO)) {
            clawServo = hardwareMap.get(Servo.class, "claw");
            clawServo.scaleRange(0.3, 0.5);
        }

        if (requiredHardware.contains(Hardware.BASE_SERVO_1)) {
            leftIntakeServo = hardwareMap.get(Servo.class, "left_intake_servo");
            leftIntakeServo.setDirection(Servo.Direction.FORWARD);
        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_1)) {
            rightIntakeServo = hardwareMap.get(Servo.class, "right_intake_servo");
            rightIntakeServo.setDirection(Servo.Direction.REVERSE);
        }
        // Imu
        BNO055IMU.Parameters parameters = new BNO055IMU.Parameters();
        parameters.angleUnit = BNO055IMU.AngleUnit.DEGREES;
        parameters.accelUnit = BNO055IMU.AccelUnit.METERS_PERSEC_PERSEC;
        parameters.calibrationDataFile = "AdafruitIMUCalibration.json";
        parameters.loggingEnabled = true;
        parameters.loggingTag = "IMU";
        this.imu = hardwareMap.get(BNO055IMU.class, "imu");
        this.imu.initialize(parameters);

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
     * @param gamepad1    The gamepad 1 reference
     * @param gamepad2    The gamepad 2 reference
     * @return A new or already existing HardwareManager instance
     */
    public static HardwareManager initialize(HardwareMap hardwareMap, Telemetry telemetry,
                                             Gamepad gamepad1, Gamepad gamepad2, IUseHardware[] hardwareUsers) {
        if (instance == null) {
            instance = new HardwareManager(hardwareMap, telemetry, gamepad1, gamepad2, hardwareUsers);
        }
        return instance;
    }

    /**
     * @return The instance of the HardwareManager
     */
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

    /**
     * Resets all dead wheel encoders to 0
     */
    public void resetEncoders() {
        leftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        rightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    /**
     * Opens the camera to be ready to use
     */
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

    /**
     * Closes camera at the end of usage
     */
    public void closeCamera() {
        this.camera.closeCameraDeviceAsync(() -> telemetry.addLine("Cam Newton Closed"));
    }

    /**
     * Waits for the camera to be ready
     * @throws TimeoutException When there is an interruption during the wait
     */
    public void waitForCamera() throws TimeoutException {
        for (int i = 0; i < 10; i++) {
            if (isCameraReady) {
                return;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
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

    public DcMotor getRightVerticalSlide() {
        return rightVerticalSlide;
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

    public Servo getLeftIntakeServo() {
        return leftIntakeServo;
    }

    public Servo getRightIntakeServo() {
        return rightIntakeServo;
    }

    public BNO055IMU getImu() {
        return imu;
    }

    public OpenCvCamera getCamera() {
        return camera;
    }
}
