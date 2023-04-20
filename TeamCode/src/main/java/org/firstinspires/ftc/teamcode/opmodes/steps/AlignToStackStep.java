package org.firstinspires.ftc.teamcode.opmodes.steps;


import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.PoseStep;

public class AlignToStackStep extends PoseStep {
    double initialX;
    double initialY;


    static double CONE_DIAMETER = 12;

    public AlignToStackStep(double xPos, double yPos, double heading) {
        super(xPos, yPos, heading + Math.atan((xPos-150)/(CONE_DIAMETER-yPos)));
    }

//    public static IStep getTurnAction(double x, double y, State state) {
//        double heading;
//        try {
//            heading = Math.PI/2 + );
//        } catch (StatePropertyNotFoundException e) {
//            throw new RuntimeException(e.getMessage());
//        }
//        return new PoseStep(x, y, heading);
//    }

    @Override
    public void init(State state) {
        try {
            this.initialX = state.getValue(StateKeys.ROBOT_X);
            this.initialY = state.getValue(StateKeys.ROBOT_Y);
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }
        super.init(state);

    }
}
