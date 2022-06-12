package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class HardwareManager {
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry) {}

    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;

    // initialize hardware map
    public static void initialize(HardwareMap hardwareMap, Telemetry telemetry){
        DcMotor leftFront = hardwareMap.get(DcMotor.class, "left_front");
        DcMotor rightFront = hardwareMap.get(DcMotor.class, "right_front");
        DcMotor leftBack = hardwareMap.get(DcMotor.class, "left_back");
        DcMotor rightBack = hardwareMap.get(DcMotor.class, "right_back");
    }

    // get new instance of HardwareManager
    public static HardwareManager getInstance(){
        return new HardwareManager(null, null);
    }

    /**
     * The following functions get their respective encoders: X1, X2, and Y.
     * @return DcMotor
     */
    public DcMotor getX1Encoder() {
        return leftFront;
    }

    public DcMotor getX2Encoder() {
        return rightFront;
    }

    public DcMotor getYEncoder() {
        return rightBack;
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

    public DcMotor getYRightBack() {
        return rightBack;
    }
}
