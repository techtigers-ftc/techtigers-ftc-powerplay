package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Controls the dropper on the robot
 */
public class ArmOutput implements IOutput<ArmInstructions>, IUseHardware {
    private final Servo rotation;
    private final Servo leftBase;
    private final Servo rightBase;
    private final Servo joint;
    private final Servo claw;

    /**
     * Initialized the dropper servos
     *
     * @param rotation The servo that controls the dropper rotation
     * @param leftBase The left servo that controls the dropper base
     * @param rightBase The right servo that controls the dropper base
     * @param joint The servo that controls the dropper joint
     * @param claw The servo that controls the dropper claw
     */
    public ArmOutput(Servo rotation, Servo leftBase, Servo rightBase, Servo joint, Servo claw) {
        this.rotation = rotation;
        this.leftBase = leftBase;
        this.rightBase = rightBase;
        this.joint = joint;
        this.claw = claw;
    }

    @Override
    public void update(ArmInstructions instructions) throws StatePropertyNotFoundException {
        this.rotation.setPosition(instructions.getRotationPosition());
        this.leftBase.setPosition(instructions.getBasePosition());
        this.rightBase.setPosition(instructions.getBasePosition());
        this.joint.setPosition(instructions.getJointPosition());
        this.claw.setPosition(instructions.getClawPosition());
    }


    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.BASE_SERVO_1,
                Hardware.BASE_SERVO_2,
                Hardware.JOIN_SERVO,
                Hardware.CLAW_SERVO,
                Hardware.ROTATION_SERVO
        };
    }
}
