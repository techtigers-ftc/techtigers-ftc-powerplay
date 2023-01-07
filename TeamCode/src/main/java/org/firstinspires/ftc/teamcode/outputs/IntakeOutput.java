package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.outputinstructions.IntakeInstructions;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.outputs.IOutput;

/**
 * Controls the dropper on the robot
 */
public class IntakeOutput implements IOutput<IntakeInstructions>, IUseHardware {
    private final Servo leftSpinner;
    private final Servo rightSpinner;

    /**
     * Initialized the dropper servos
     *
     * @param leftSpinner The left servo that controls spinner
     * @param rightSpinner The right servo that controls spinner
     */
    public IntakeOutput(Servo leftSpinner, Servo rightSpinner) {
        this.leftSpinner = leftSpinner;
        this.rightSpinner = rightSpinner;
    }

    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException {
        this.leftSpinner.setPosition(instructions.getSpinnerPower());
        this.rightSpinner.setPosition(instructions.getSpinnerPower());
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.HORIZONTAL_SLIDES,
                Hardware.INTAKE_SERVO_1,
                Hardware.INTAKE_SERVO_2,
        };
    }
}
