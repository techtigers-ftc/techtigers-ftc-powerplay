package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class HardwareManager {
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry) {}

    public static void initialize(HardwareMap hardwareMap, Telemetry telemetry){}

    public static HardwareManager getInstance(){
        return new HardwareManager(null, null);
    }

    // Implement methods above. Most of it can be copy pasted from last year's code
    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor leftBack;
    private DcMotor rightBack;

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
}
