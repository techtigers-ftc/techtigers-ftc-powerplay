package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.outputinstructions.SwivelCameraInstructions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.processors.ISubprocessor;

public class SwivelCameraSubprocessor implements ISubprocessor<SwivelCameraInstructions> {
    double[] TOP_RIGHT = new double[]{-87.63, 179.07};
    double[] TOP_LEFT = new double[]{87.63, 179.07};
    double[] BOTTOM_RIGHT = new double[]{-87.63, -179.07};
    double[] BOTTOM_LEFT = new double[]{87.63, -179.07};

    double[][] images = new double[][]{TOP_RIGHT, TOP_LEFT, BOTTOM_RIGHT, BOTTOM_LEFT};

    double MULTIPLYING_CONSTANT = 0.00555555555;
    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public SwivelCameraInstructions process(State state) throws StatePropertyNotFoundException {
        double left = 0;
        double right = 0;

        if (state.getValue(StateKeys.IS_LEFT_CAMERA_DETECTING) == 1){

        }


        return new SwivelCameraInstructions(0,0);
    }

    private double angleToPower(double angle){
        return 0.00555555555 * angle;
    }

    private boolean isImageValid(String pos, State state, double[] image) throws StatePropertyNotFoundException {
        if (pos == "left"){
            double robotX = state.getValue(StateKeys.ROBOT_X);
            double robotY = state.getValue(StateKeys.ROBOT_Y);
            double heading = state.getValue(StateKeys.ROBOT_HEADING);

            double rightB = robotY - Math.tan(heading) * robotX;
            double rightPoint = (image[1] - rightB)/Math.tan(heading);

            double leftB = robotY - Math.tan(heading - Math.PI / 2) * robotX;
            double leftPoint = (image[1] - leftB)/Math.tan(heading - Math.PI/2);

            if (image[0] >= leftPoint && image[0] <= rightPoint){
                return true;
            }
        }

        if (pos == "right"){

            double robotX = state.getValue(StateKeys.ROBOT_X);
            double robotY = state.getValue(StateKeys.ROBOT_Y);
            double heading = state.getValue(StateKeys.ROBOT_HEADING);

            double rightB = robotY - Math.tan(heading+ Math.PI /2) * robotX;
            double rightPoint = (image[1] - rightB)/Math.tan(heading + Math.PI /2);

            double leftB = robotY - Math.tan(heading) * robotX;
            double leftPoint = (image[1] - leftB)/Math.tan(heading);

            if (image[0] >= leftPoint && image[0] <= rightPoint){
                return true;
            }

        }
        return false;
    }




}
