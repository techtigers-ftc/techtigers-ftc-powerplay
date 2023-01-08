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
import java.util.HashMap;
import java.util.List;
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
    private HashMap<String, Object> hardware;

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

            hardware.put("right-front", rightFront);
            hardware.put("right-back", rightBack);
            hardware.put("left-front", leftFront);
            hardware.put("left-back", leftBack);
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
            hardware.put("left-horizontal-slide", leftHorizontalSlide);
            hardware.put("right-horizontal-slide", rightHorizontalSlide);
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
            hardware.put("left-vertical-slide", leftVerticalSlide);
            hardware.put("right-vertical-slide", rightVerticalSlide);
        }

        // Servos
        if (requiredHardware.contains(Hardware.ROTATION_SERVO)) {
            rotationServo = hardwareMap.get(Servo.class, "rotation");
            rotationServo.setDirection(Servo.Direction.REVERSE);
            hardware.put("rotation-servo", rotationServo);


        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_1)) {
            leftBaseServo = hardwareMap.get(Servo.class, "left_base");
            leftBaseServo.setDirection(Servo.Direction.FORWARD);
            hardware.put("left-base-servo", leftBaseServo);
        }
        if (requiredHardware.contains(Hardware.BASE_SERVO_2)) {
            rightBaseServo = hardwareMap.get(Servo.class, "right_base");
            rightBaseServo.setDirection(Servo.Direction.REVERSE);
            hardware.put("right-base-servo", rightBaseServo);
        }
        if (requiredHardware.contains(Hardware.JOIN_SERVO)) {
            jointServo = hardwareMap.get(Servo.class, "joint");
            jointServo.setDirection(Servo.Direction.REVERSE);
            hardware.put("joint-servo", jointServo);
        }
        if (requiredHardware.contains(Hardware.CLAW_SERVO)) {
            clawServo = hardwareMap.get(Servo.class, "claw");
            clawServo.scaleRange(0.3, 0.5);
            hardware.put("claw-servo", clawServo);
        }

        if (requiredHardware.contains(Hardware.INTAKE_SERVO_1)) {
            leftIntakeServo = hardwareMap.get(Servo.class, "left_intake_servo");
            leftIntakeServo.setDirection(Servo.Direction.FORWARD);
            hardware.put("left-intake-servo", leftIntakeServo);
        }
        if (requiredHardware.contains(Hardware.INTAKE_SERVO_2)) {
            rightIntakeServo = hardwareMap.get(Servo.class, "right_intake_servo");
            rightIntakeServo.setDirection(Servo.Direction.REVERSE);
            hardware.put("right-intake-servo", rightIntakeServo);
        }
        // Imu

        if (requiredHardware.contains(Hardware.IMU)) {
            BNO055IMU.Parameters parameters = new BNO055IMU.Parameters();
            parameters.angleUnit = BNO055IMU.AngleUnit.DEGREES;
            parameters.accelUnit = BNO055IMU.AccelUnit.METERS_PERSEC_PERSEC;
            parameters.calibrationDataFile = "AdafruitIMUCalibration.json";
            parameters.loggingEnabled = true;
            parameters.loggingTag = "IMU";
            this.imu = hardwareMap.get(BNO055IMU.class, "imu");
            this.imu.initialize(parameters);
            hardware.put("imu", imu);
        }

        if (requiredHardware.contains(Hardware.CAMERA)) {
            int cameraMonitorViewId = hardwareMap.appContext.getResources().getIdentifier("cameraMonitorViewId", "id", hardwareMap.appContext.getPackageName());
            camera = OpenCvCameraFactory.getInstance().createWebcam(hardwareMap.get(WebcamName.class, "Camera"), cameraMonitorViewId);
            this.isCameraReady = false;
            hardware.put("camera", camera);
        }
        this.telemetry = telemetry;

        if (requiredHardware.contains(Hardware.GAMEPAD1)) {
            this.gamepad1 = gamepad1;
            hardware.put("gamepad1", gamepad1);
        }
        if (requiredHardware.contains(Hardware.GAMEPAD2)) {
            this.gamepad2 = gamepad2;
            hardware.put("gamepad2", gamepad2);
        }

        this.hardware = new HashMap<String, Object>() {
        };


        for (IUseHardware hardwareUser:hardwareUsers) {
            hardwareUser.setHardware(this);
        };
    };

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
     *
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

    public Object getHardware(String key){
        return hardware.get(key);
    };

    /**
     * Initializes hardware on the robot. Gets the hardware from the inputs and outputs to set in
     * the hardware manager. Then sets the necessary hardware back in the inputs and outputs
     *
     * @param hardware All the hardware required for the robot
     */
    @Override
    public void init(IUseHardware[] hardware) {

    }
}
