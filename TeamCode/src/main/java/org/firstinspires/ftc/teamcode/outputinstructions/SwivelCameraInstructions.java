package org.firstinspires.ftc.teamcode.outputinstructions;

import team.techtigers.ftc.core.IInstructions;

public class SwivelCameraInstructions implements IInstructions {
    private final double left;
    private final double right;

    /**
     * Instructions for swiveling cameras
     */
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
