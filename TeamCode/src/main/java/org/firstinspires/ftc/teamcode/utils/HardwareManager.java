package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraFactory;
import org.openftc.easyopencv.OpenCvCameraRotation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeoutException;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;

/**
 * This class stores instances of all the hardware on the robot
 */
public class HardwareManager implements IHardwareManager {
    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;
    private DcMotor leftHorizontalSlide;
    private DcMotor rightHorizontalSlide;
    private DcMotor leftVerticalSlide;
    private DcMotor rightVerticalSlide;
    private Servo rotationServo1;
    private Servo rotationServo2;
    private Servo leftBaseServo;
    private Servo rightBaseServo;
    private Servo leftJointServo;
    private Servo rightJointServo;
    private Servo wristServo;
    private Servo clawServo;
    private Servo leftIntakeServo;
    private Servo rightIntakeServo;
    private Servo cameraServo;
    private final Gamepad gamepad1;
    private final Gamepad gamepad2;
    private final Telemetry telemetry;
    private WebcamName camera;
    private boolean isCameraReady;
    private static HardwareManager instance;
    private HashMap<Hardware, Object> hardware;
    private final HardwareMap hardwareMap;
    private OpenCvCamera openCvCamera;
    private Servo intakeClaw;
    private DistanceSensor distanceSensor;
    private boolean resetHorizontals = false;

    /**
     * Initialize motors in HardwareManager
     *
     * @param hardwareMap The map to the hardware on the robot
     * @param telemetry   The Telemetry object from the OpMode
     */
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry,
                            Gamepad gamepad1, Gamepad gamepad2) {
        this.telemetry = telemetry;
        this.hardwareMap = hardwareMap;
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
                                             Gamepad gamepad1, Gamepad gamepad2) {
        if (instance == null) {
            instance = new HardwareManager(hardwareMap, telemetry, gamepad1, gamepad2);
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
     * Waits for the camera to be ready
     *
     * @throws TimeoutException When there is an interruption during the wait
     */
    private void waitForCamera() {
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
    }


    /**
     * The following functions get their respective systems on the robot
     *
     * @return A reference to a system on the robot
     */
    public Object getHardware(Hardware key) {
        return hardware.get(key);
    }

    /**
     * Initializes all hardware requested
     *
     * @param hardwareUsers An array containing all requested hardware
     */
    public void init(IUseHardware[] hardwareUsers) {
        ArrayList<Hardware> requiredHardware = new ArrayList<>();
        isCameraReady = false;

        for (IUseHardware user : hardwareUsers) {
            for (Hardware hardware : user.getRequiredHardware()) {
                if (!requiredHardware.contains(hardware)) {
                    requiredHardware.add(hardware);
                }
            }
        }

        this.hardware = new HashMap<Hardware, Object>() {
        };

        if (requiredHardware.contains(Hardware.LEFT_FRONT)) {
            leftFront = hardwareMap.get(DcMotor.class, "left_front");
            leftFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            hardware.put(Hardware.LEFT_FRONT, leftFront);
            leftFront.setDirection(DcMotorSimple.Direction.FORWARD);
        }

        if (requiredHardware.contains(Hardware.RIGHT_FRONT)) {
            rightFront = hardwareMap.get(DcMotor.class, "right_front");
            rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            hardware.put(Hardware.RIGHT_FRONT, rightFront);
            rightFront.setDirection(DcMotorSimple.Direction.REVERSE);
        }

        if (requiredHardware.contains(Hardware.LEFT_BACK)) {
            leftBack = hardwareMap.get(DcMotor.class, "left_back");
            leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            hardware.put(Hardware.LEFT_BACK, leftBack);
            leftBack.setDirection(DcMotorSimple.Direction.FORWARD);
        }
        if (requiredHardware.contains(Hardware.RIGHT_BACK)) {
            rightBack = hardwareMap.get(DcMotor.class, "right_back");
            rightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            rightBack.setDirection(DcMotorSimple.Direction.REVERSE);
            rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            hardware.put(Hardware.RIGHT_BACK, rightBack);

        }

        if (requiredHardware.contains(Hardware.RIGHT_ENCODER)) {
            hardware.put(Hardware.RIGHT_ENCODER, rightBack);
            rightBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            rightBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        if (requiredHardware.contains(Hardware.LEFT_ENCODER)) {
            hardware.put(Hardware.LEFT_ENCODER, rightFront);
            rightFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            rightFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        if (requiredHardware.contains(Hardware.BACK_ENCODER)) {
            hardware.put(Hardware.BACK_ENCODER, leftBack);
            leftBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            leftBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        // Horizontal slides
        if (requiredHardware.contains(Hardware.LEFT_HORIZONTAL_SLIDE)) {
            leftHorizontalSlide = hardwareMap.get(DcMotor.class, "left_horizontal_slide");
            leftHorizontalSlide.setDirection(DcMotorSimple.Direction.FORWARD);
//            leftHorizontalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            leftHorizontalSlide.setTargetPosition(0);
            leftHorizontalSlide.setPower(1);
            leftHorizontalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            hardware.put(Hardware.LEFT_HORIZONTAL_SLIDE, leftHorizontalSlide);
        }

        if (requiredHardware.contains(Hardware.RIGHT_HORIZONTAL_SLIDE)) {
            rightHorizontalSlide = hardwareMap.get(DcMotor.class, "right_horizontal_slide");
            rightHorizontalSlide.setDirection(DcMotorSimple.Direction.REVERSE);
//            rightHorizontalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightHorizontalSlide.setTargetPosition(0);
            rightHorizontalSlide.setPower(1);
            rightHorizontalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            hardware.put(Hardware.RIGHT_HORIZONTAL_SLIDE, rightHorizontalSlide);
        }

        // Vertical slides
        if (requiredHardware.contains(Hardware.LEFT_VERTICAL_SLIDE)) {
            leftVerticalSlide = hardwareMap.get(DcMotor.class, "left_vertical_slide");
            leftVerticalSlide.setDirection(DcMotorSimple.Direction.REVERSE);
//            leftVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            leftVerticalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            leftVerticalSlide.setTargetPosition(0);
            leftVerticalSlide.setPower(1);
            leftVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            hardware.put(Hardware.LEFT_VERTICAL_SLIDE, leftVerticalSlide);
        }

        if (requiredHardware.contains(Hardware.RIGHT_VERTICAL_SLIDE)) {
            rightVerticalSlide = hardwareMap.get(DcMotor.class, "right_vertical_slide");
            rightVerticalSlide.setDirection(DcMotorSimple.Direction.FORWARD);
//            rightVerticalSlide.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightVerticalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            rightVerticalSlide.setTargetPosition(0);
            rightVerticalSlide.setPower(1);
            hardware.put(Hardware.RIGHT_VERTICAL_SLIDE, rightVerticalSlide);
            rightVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        }

        // Servos
        if (requiredHardware.contains(Hardware.ROTATION_SERVO_1)) {
            rotationServo1 = hardwareMap.get(Servo.class, "rotation_1");
            rotationServo1.setDirection(Servo.Direction.REVERSE);
            hardware.put(Hardware.ROTATION_SERVO_1, rotationServo1);
        }
        if (requiredHardware.contains(Hardware.ROTATION_SERVO_2)) {
            rotationServo2 = hardwareMap.get(Servo.class, "rotation_2");
            rotationServo2.setDirection(Servo.Direction.REVERSE);
            hardware.put(Hardware.ROTATION_SERVO_2, rotationServo2);
        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_1)) {
            leftBaseServo = hardwareMap.get(Servo.class, "left_base");
            leftBaseServo.setDirection(Servo.Direction.FORWARD);
            hardware.put(Hardware.BASE_SERVO_1, leftBaseServo);
        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_2)) {
            rightBaseServo = hardwareMap.get(Servo.class, "right_base");
            rightBaseServo.setDirection(Servo.Direction.REVERSE);
            hardware.put(Hardware.BASE_SERVO_2, rightBaseServo);
        }
        if (requiredHardware.contains(Hardware.JOINT_SERVO_1)) {
            leftJointServo = hardwareMap.get(Servo.class, "joint_1");
            leftJointServo.setDirection(Servo.Direction.FORWARD);
            hardware.put(Hardware.JOINT_SERVO_1, leftJointServo);
        }
        if (requiredHardware.contains(Hardware.JOINT_SERVO_2)) {
            rightJointServo = hardwareMap.get(Servo.class, "joint_2");
            rightJointServo.setDirection(Servo.Direction.REVERSE);
            hardware.put(Hardware.JOINT_SERVO_2, rightJointServo);
        }
        if (requiredHardware.contains(Hardware.CLAW_SERVO)) {
            clawServo = hardwareMap.get(Servo.class, "claw");
            clawServo.scaleRange(0.25, 0.4);
            clawServo.setDirection(Servo.Direction.REVERSE);
            hardware.put(Hardware.CLAW_SERVO, clawServo);
        }
        if (requiredHardware.contains(Hardware.WRIST_SERVO)) {
            wristServo = hardwareMap.get(Servo.class, "wrist");
            wristServo.setDirection(Servo.Direction.REVERSE);
            wristServo.scaleRange(0.33, 0.61);
            hardware.put(Hardware.WRIST_SERVO, wristServo);
        }

        if (requiredHardware.contains(Hardware.INTAKE_SERVO_1)) {
            leftIntakeServo = hardwareMap.get(Servo.class, "left_intake_servo");
            leftIntakeServo.setDirection(Servo.Direction.REVERSE);
            hardware.put(Hardware.INTAKE_SERVO_1, leftIntakeServo);
        }
        if (requiredHardware.contains(Hardware.INTAKE_SERVO_2)) {
            rightIntakeServo = hardwareMap.get(Servo.class, "right_intake_servo");
            rightIntakeServo.setDirection(Servo.Direction.FORWARD);
            hardware.put(Hardware.INTAKE_SERVO_2, rightIntakeServo);
        }
        if (requiredHardware.contains(Hardware.INTAKE_CLAW)) {
            intakeClaw = hardwareMap.get(Servo.class, "intake_claw");
            intakeClaw.setDirection(Servo.Direction.FORWARD);
            intakeClaw.scaleRange(0, 0.4);
            hardware.put(Hardware.INTAKE_CLAW, intakeClaw);
        }
        if (requiredHardware.contains(Hardware.DISTANCE_SENSOR)) {
            distanceSensor = hardwareMap.get(DistanceSensor.class, "distance_sensor");
            hardware.put(Hardware.DISTANCE_SENSOR, distanceSensor);
        }
        // Imu
        if (requiredHardware.contains(Hardware.IMU)) {
            BNO055IMU.Parameters parameters = new BNO055IMU.Parameters();
            parameters.angleUnit = BNO055IMU.AngleUnit.DEGREES;
            parameters.accelUnit = BNO055IMU.AccelUnit.METERS_PERSEC_PERSEC;
            parameters.calibrationDataFile = "AdafruitIMUCalibration.json";
            parameters.loggingEnabled = true;
            parameters.loggingTag = "IMU";
            BNO055IMU imu = hardwareMap.get(BNO055IMU.class, "imu");
            imu.initialize(parameters);
            hardware.put(Hardware.IMU, imu);
        }

        if (requiredHardware.contains(Hardware.RIGHT_CAMERA_REF)) {
            camera = hardwareMap.get(WebcamName.class, "right_camera");
            hardware.put(Hardware.RIGHT_CAMERA_REF, camera);
        }

        if (requiredHardware.contains(Hardware.RIGHT_CAMERA_ID)) {
            int cameraMonitorViewId = hardwareMap.appContext.getResources().getIdentifier("cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
            hardware.put(Hardware.RIGHT_CAMERA_ID, cameraMonitorViewId);
        }

        if (requiredHardware.contains(Hardware.LEFT_CAMERA_REF)) {
            camera = hardwareMap.get(WebcamName.class, "left_camera");
            hardware.put(Hardware.LEFT_CAMERA_REF, camera);
        }

        if (requiredHardware.contains(Hardware.LEFT_CAMERA_ID)) {
            int cameraMonitorViewId = hardwareMap.appContext.getResources().getIdentifier("cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
            hardware.put(Hardware.LEFT_CAMERA_ID, cameraMonitorViewId);
        }

        if (requiredHardware.contains(Hardware.OPENCV_CAMERA)) {
            int cameraMonitorViewId = hardwareMap.appContext.getResources().getIdentifier("cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
            openCvCamera = OpenCvCameraFactory.getInstance().createWebcam(hardwareMap.get(WebcamName.class, "right_camera"), cameraMonitorViewId);
            SleeveDetection sleeveDetection = new SleeveDetection();
            openCvCamera.setPipeline(sleeveDetection);
            openCvCamera.openCameraDeviceAsync(new OpenCvCamera.AsyncCameraOpenListener() {
                @Override
                public void onOpened() {
                    openCvCamera.startStreaming(320, 240, OpenCvCameraRotation.SIDEWAYS_LEFT);
                    isCameraReady = true;
                }

                @Override
                public void onError(int errorCode) {
                }
            });

            hardware.put(Hardware.OPENCV_CAMERA, openCvCamera);
        }
        if (requiredHardware.contains(Hardware.GAMEPAD_1)) {
            hardware.put(Hardware.GAMEPAD_1, gamepad1);
        }
        if (requiredHardware.contains(Hardware.GAMEPAD_2)) {
            hardware.put(Hardware.GAMEPAD_2, gamepad2);
        }

        if (requiredHardware.contains(Hardware.OPENCV_CAMERA)) {
            waitForCamera();
        }

        if (requiredHardware.contains(Hardware.CAMERA_SERVO)) {
            cameraServo = hardwareMap.get(Servo.class, "camera_servo");
            hardware.put(Hardware.CAMERA_SERVO, cameraServo);
        }

        for (IUseHardware hardwareUser : hardwareUsers) {
            hardwareUser.setHardware(this);
        }
    }

    /**
     * Releases any resources that may have been allocated during initalization
     */
    public void cleanup() {
        if (openCvCamera != null) {
            this.openCvCamera.closeCameraDeviceAsync(() -> telemetry.addLine("Cam Newton Closed"));
        }
    }

    public void resetHorizontalEncoders() {
        rightHorizontalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightHorizontalSlide.setPower(1);
        rightHorizontalSlide.setTargetPosition(0);
        rightHorizontalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftHorizontalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftHorizontalSlide.setPower(1);
        leftHorizontalSlide.setTargetPosition(0);
        leftHorizontalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void resetVerticalEncoders() {
        rightVerticalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightVerticalSlide.setPower(1);
        rightVerticalSlide.setTargetPosition(0);
        rightVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftVerticalSlide.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftVerticalSlide.setPower(1);
        leftVerticalSlide.setTargetPosition(0);
        leftVerticalSlide.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    /**
     * The following functions are all getters for different hardware properties
     */
    public Telemetry getTelemetry() {
        return telemetry;
    }

    public WebcamName getCamera() {
        return camera;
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

    public Servo getFirstRotationServo() {
        return rotationServo1;
    }

    public Servo getSecondRotationServo() {
        return rotationServo2;
    }

    public Servo getLeftBaseServo() {
        return leftBaseServo;
    }

    public Servo getRightBaseServo() {
        return rightBaseServo;
    }

    public Servo getLeftJointServo() {
        return leftJointServo;
    }

    public Servo getClawServo() {
        return clawServo;
    }

    public Servo getWristServo() {
        return wristServo;
    }

    public Servo getLeftIntakeServo() {
        return leftIntakeServo;
    }

    public Servo getRightIntakeServo() {
        return rightIntakeServo;
    }

    public Servo getIntakeClaw() {
        return intakeClaw;
    }

    public Gamepad getGamepad1() {
        return gamepad1;
    }

    public Gamepad getGamepad2() {
        return gamepad2;
    }

    public Servo getCameraServo() {
        return cameraServo;
    }
}
