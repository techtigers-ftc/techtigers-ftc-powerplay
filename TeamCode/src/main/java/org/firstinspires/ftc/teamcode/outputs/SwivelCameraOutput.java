package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.outputinstructions.SwivelCameraInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.outputs.IOutput;


public class SwivelCameraOutput implements IOutput<SwivelCameraInstructions> {
    private Servo rightServo;
    private Servo leftServo;

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.RIGHT_SWIVEL_CAM_SERVO,
                Hardware.LEFT_SWIVEL_CAM_SERVO
        };
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        rightServo = (Servo) hardwareManager.getHardware(Hardware.RIGHT_SWIVEL_CAM_SERVO);
        leftServo = (Servo) hardwareManager.getHardware(Hardware.LEFT_SWIVEL_CAM_SERVO);
        leftServo.setPosition(1);
        rightServo.setPosition(1);
    }

    /**
     * Makes a physical part robot move
     *
     * @param instructions The instruction set
     * @throws StatePropertyNotFoundException If a state value is not found
     */
    @Override
    public void update(SwivelCameraInstructions instructions) throws StatePropertyNotFoundException {
        leftServo.setPosition(instructions.getLeftPos());
        rightServo.setPosition(instructions.getRightPos());
    }
}
