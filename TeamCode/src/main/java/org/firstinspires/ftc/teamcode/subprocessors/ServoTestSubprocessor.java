package org.firstinspires.ftc.teamcode.subprocessors;

import org.firstinspires.ftc.teamcode.output_instructions.ServoTestInstructions;
import org.firstinspires.ftc.teamcode.servo_actions.IAction;
import org.firstinspires.ftc.teamcode.servo_actions.SerialAction;
import org.firstinspires.ftc.teamcode.servo_actions.ServoAction;

import java.util.HashMap;

import team.techtigers.ftc.core.Instructions;

/**
 * Model class used to test servo actions
 */

public class ServoTestSubprocessor {
    boolean isRunning = false;
    IAction currentAction = null;
    HashMap<String, Double> outputPowers = new HashMap<String, Double>();

    public ServoTestSubprocessor(){
        initializeOutputPowers(outputPowers);
    }

    public ServoTestInstructions getIntakeInstructions(Instructions baseInstructions) {

        if (baseInstructions.getValue("isBButtonPressed") == 1) {
            if ((!isRunning) && (currentAction == null)) {
                currentAction = new SerialAction(new IAction[]{
                        new ServoAction(1, 2000, 0, outputPowers, "clawPos"),
                        new ServoAction(0, 2000, 1, outputPowers, "clawPos")
                });
                currentAction.start();
                isRunning = true;
            }
        }
            if (isRunning && currentAction != null) {
                currentAction.update();

                if (currentAction.isFinished()) {
                    currentAction = null;
                    isRunning = false;
                }
            }

            if (currentAction != null) {
                System.out.println(currentAction.isFinished());
            }
        return new ServoTestInstructions(outputPowers.get("clawPos"), outputPowers.get("leftSlidePower"), outputPowers.get("rightSlidePower"));
    }
    private void initializeOutputPowers( HashMap<String, Double> outputPowers){
        outputPowers.put("clawPos",0.0);
        outputPowers.put("leftSlidePower",0.0);
        outputPowers.put("rightSlidePower", 0.0);

    }
}
