package org.firstinspires.ftc.teamcode.subprocessors;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.servo_actions.IAction;
import org.firstinspires.ftc.teamcode.servo_actions.ServoAction;

import java.util.HashMap;

import team.techtigers.ftc.core.Instructions;

public class IntakeSubprocessor {
    boolean isRunning = false;
    IAction currentAction = null;
    HashMap<String, Double> outputPowers = new HashMap<String, Double>();

    public IntakeSubprocessor(){
        initializeOutputPowers(outputPowers);
    }

    public IntakeInstructions getIntakeInstructions(Instructions baseInstructions) {

        if (baseInstructions.getValue("isBButtonPressed") == 1) {

            if ((!isRunning) && (currentAction == null)) {
                currentAction = new ServoAction(0.5, 2, 0, outputPowers, "clawPos");
                isRunning = true;
            }
            if (isRunning && currentAction != null) {
                currentAction.update();
                if (currentAction.isFinished()) {
                    currentAction = null;
                    isRunning = false;
                }
            }
        }
        return new IntakeInstructions(outputPowers.get("clawPos"), outputPowers.get("leftSlidePower"), outputPowers.get("rightSlidePower"));
    }
    private void initializeOutputPowers( HashMap<String, Double> outputPowers){
        outputPowers.put("clawPos",0.0);
        outputPowers.put("leftSlidePower",0.0);
        outputPowers.put("rightSlidePower", 0.0);

    }
}
