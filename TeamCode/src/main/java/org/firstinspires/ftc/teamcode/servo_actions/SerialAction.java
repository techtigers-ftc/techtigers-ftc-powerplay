package org.firstinspires.ftc.teamcode.servo_actions;

public class SerialAction implements IAction{
    IAction[] actions;
    int index = -1;
    IAction currentAction;

    public SerialAction(IAction[] actions){
        this.actions = actions;
    }

    /**
     * Updates the values of the motor or servo
     */
    @Override
    public void update() {

        currentAction.update();
        if (currentAction.isFinished()){
            gotoNextAction();
        }

    }

    private void gotoNextAction() {
        this.index++;

        if (index == actions.length){
            return;
        }

        this.currentAction = this.actions[index];
        this.currentAction.start();
    }

    /**
     * Returns whether the motor or servo is done with the action
     *
     * @return if the servo has finished going to its position
     */
    @Override
    public boolean isFinished() {
        if (index == actions.length){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Allows the motor or servo to initiServoActionalize its values before doing any update calculations
     */
    @Override
    public void start() {
        gotoNextAction();
    }
}
