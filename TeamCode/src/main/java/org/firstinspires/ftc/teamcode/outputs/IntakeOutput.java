package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.outputs.IOutput;

/**
 * Controls the intake on the robot
 */
public class IntakeOutput implements IOutput<IntakeInstructions>, IUseHardware {
    private Servo leftIntake;
    private Servo rightIntake;
    private Servo claw;

    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException {
        this.leftIntake.setPosition(instructions.getIntakePosition());
        this.rightIntake.setPosition(instructions.getIntakePosition() - 0.04);
        this.claw.setPosition(instructions.getClawPosition());
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.INTAKE_SERVO_1,
                Hardware.INTAKE_SERVO_2,
                Hardware.INTAKE_CLAW,
        };
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        leftIntake = (Servo) hardwareManager.getHardware(Hardware.INTAKE_SERVO_1);
        rightIntake = (Servo) hardwareManager.getHardware(Hardware.INTAKE_SERVO_2);
        claw = (Servo) hardwareManager.getHardware(Hardware.INTAKE_CLAW);
        leftIntake.setPosition(0);
        rightIntake.setPosition(0);
        claw.setPosition(0);
    }
}
