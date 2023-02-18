package team.techtigers.ftc.core;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

/**
 * Contract for a class that manages the initialization and cleanup of all robot hardware
 */
public interface IHardwareManager {
    /**
     * returns a hardware object based on a given key
     */
    Object getHardware(Hardware key);

    void init(IUseHardware[] iUseHardware);

    void cleanup();
}
