package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class HardwareManager {
    private HardwareManager(HardwareMap hardwareMap, Telemetry telemetry) {}

    public static void initialize(HardwareMap hardwareMap, Telemetry telemetry){}

    public static HardwareManager getInstance(){
        return new HardwareManager(null, null);
    }

    // Implement methods above. Most of it can be copy pasted from last year's code
}
