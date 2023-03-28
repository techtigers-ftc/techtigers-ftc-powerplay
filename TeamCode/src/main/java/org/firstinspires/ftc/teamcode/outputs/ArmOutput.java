package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Controls the dropper on the robot
 */
public class ArmOutput implements IOutput<ArmInstructions> {
    private Servo rotation1;
    private Servo rotation2;
    private Servo leftBase;
    private Servo rightBase;
    private Servo leftJoint;
    private Servo rightJoint;
    private Servo wrist;
    private Servo claw;

    /**
     * Initialized the dropper servos
     */
    public ArmOutput() {
    }

    @Override
    public void update(ArmInstructions instructions) throws StatePropertyNotFoundException {
        this.rotation1.setPosition(instructions.getRotationPosition());
        this.rotation2.setPosition(instructions.getRotationPosition());
        this.leftBase.setPosition(instructions.getBasePosition());
        this.rightBase.setPosition(instructions.getBasePosition());
        this.wrist.setPosition(instructions.getWristPosition());
        this.leftJoint.setPosition(instructions.getJointPosition());
        this.rightJoint.setPosition(instructions.getJointPosition());
        this.claw.setPosition(instructions.getClawPosition());
    }


    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.BASE_SERVO_1,
                Hardware.BASE_SERVO_2,
                Hardware.JOINT_SERVO_1,
                Hardware.JOINT_SERVO_2,
                Hardware.CLAW_SERVO,
                Hardware.WRIST_SERVO,
                Hardware.ROTATION_SERVO_1,
                Hardware.ROTATION_SERVO_2
        };
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        rotation1 = (Servo) hardwareManager.getHardware(Hardware.ROTATION_SERVO_1);
        rotation2 = (Servo) hardwareManager.getHardware(Hardware.ROTATION_SERVO_2);
        leftBase = (Servo) hardwareManager.getHardware(Hardware.BASE_SERVO_1);
        rightBase = (Servo) hardwareManager.getHardware(Hardware.BASE_SERVO_2);
        leftJoint = (Servo) hardwareManager.getHardware(Hardware.JOINT_SERVO_1);
        rightJoint = (Servo) hardwareManager.getHardware(Hardware.JOINT_SERVO_2);
        wrist = (Servo) hardwareManager.getHardware(Hardware.WRIST_SERVO);
        claw = (Servo) hardwareManager.getHardware(Hardware.CLAW_SERVO);
        claw.setPosition(1);
    }
}
