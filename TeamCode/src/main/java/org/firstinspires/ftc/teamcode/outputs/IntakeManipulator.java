package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;
import org.firstinspires.ftc.teamcode.servo_actions.IAction;
import org.firstinspires.ftc.teamcode.servo_actions.ServoAction;

import javax.net.ServerSocketFactory;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class IntakeManipulator implements IOutput<IntakeInstructions> {
    IAction currentAction;
    Servo servo1;
    Servo servo2;
    State state;
    public IntakeManipulator(Servo servo1, Servo servo2, State state){
        this.servo2 = servo2;
        this.servo1 = servo1;
        this.state = state;
    }
    /**
     * Makes a physical part robot move
     *
     * @param instructions The instruction set
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(IntakeInstructions instructions) throws StatePropertyNotFoundException {
        if (currentAction == null && instructions.servo1Duration != state.getValue(StateKeys.INTAKE_SERVO_POSITION)){
            currentAction = new ServoAction(servo1, instructions.servo1TargetPos, (long) instructions.servo1Duration);
        }
        if (currentAction != null){
            currentAction.update();
        }
        if (currentAction.isFinished()){
            currentAction = null;
        }
    }
}
