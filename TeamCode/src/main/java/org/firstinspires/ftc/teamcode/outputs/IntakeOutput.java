package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.outputs.IOutput;

/**
 * Controls the dropper on the robot
 */
public class IntakeOutput implements IOutput<IntakeInstructions>, IUseHardware {
    private Servo leftSpinner;
    private Servo rightSpinner;

    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException {
        this.leftSpinner.setPosition(instructions.getSpinnerPower());
        this.rightSpinner.setPosition(instructions.getSpinnerPower());
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.INTAKE_SERVO_1,
                Hardware.INTAKE_SERVO_2,
        };
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        leftSpinner = (Servo) hardwareManager.getHardware(Hardware.INTAKE_SERVO_1);
        rightSpinner = (Servo) hardwareManager.getHardware(Hardware.INTAKE_SERVO_2);
        leftSpinner.setPosition(0.5);
        rightSpinner.setPosition(0.5);
    }
}
