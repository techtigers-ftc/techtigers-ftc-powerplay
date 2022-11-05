package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.IOutput;

/***
Controls the Intake Servos
 */

public class IntakeManipulator implements IOutput<IntakeInstructions>{
    private Servo leftIntakeServo;
    private Servo rightIntakeServo;
    /***
    Initializes Intake Servos
     * @param leftIntakeServo servo that controls the dropper rotation
     * @param rightIntakeServo The servo that controls the dropper extension
     */


    public IntakeManipulator(Servo leftIntakeServo, Servo rightIntakeServo){
        this.leftIntakeServo = leftIntakeServo;
        this.rightIntakeServo = rightIntakeServo;
    }


    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException {
        this.leftIntakeServo.setPosition(instructions.intakePower * -1);
        this.rightIntakeServo.setPosition(instructions.intakePower);
    }
}
