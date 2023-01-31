package org.firstinspires.ftc.teamcode.outputinstructions;

import team.techtigers.ftc.core.IInstructions;

public class SwivelCameraInstructions implements IInstructions {

    /**
     * Will return the command that is passed to the instructions
     *
     * @return A string that represents a command
     */
    private double left;
    private double right;

    public SwivelCameraInstructions(double left, double right){
        this.left = left;
        this.right = right;
    }

    @Override
    public String getCommand() {
        return null;
    }

    public double getLeftPos(){
        return left;
    }
    public double getRightPos(){
        return right;
    }
}
