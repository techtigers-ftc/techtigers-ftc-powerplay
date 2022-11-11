package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.output_instructions.ServoTestInstructions;
import org.firstinspires.ftc.teamcode.servo_actions.IAction;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class ServoTestManipulator implements IOutput<ServoTestInstructions>, IInput{
    IAction currentAction;
    Servo clawServo;
    DcMotor leftIntakeMotor;
    DcMotor rightIntakeMotor;
    State state;
    public ServoTestManipulator(DcMotor leftIntakeMotor, DcMotor rightIntakeMotor, Servo clawServo, State state){
        this.clawServo = clawServo;
        this.state = state;
        currentAction = null;
        this.rightIntakeMotor = rightIntakeMotor;
        this.leftIntakeMotor = leftIntakeMotor;
    }
    /**
     * Makes a physical part robot move
     *
     * @param instructions The instruction set
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(ServoTestInstructions instructions) throws StatePropertyNotFoundException {
        clawServo.setPosition(instructions.clawServoPos);
        state.setValue(StateKeys.INTAKE_SERVO_POSITION, clawServo.getPosition());
        leftIntakeMotor.setPower(instructions.leftMotorPower);
        rightIntakeMotor.setPower(instructions.rightMotorPower);
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.INTAKE_SERVO_POSITION, clawServo.getPosition());
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
    }
}
