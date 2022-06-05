package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class Localizer implements IInput {
    /**
     * Finds the total movement for the robot in a small frame of time based on encoder movement
     */
    private final double L  = 1; // Dist between left and right encoder
    private final double B = 1; // Dist between midpoint of encoder left and right and the back encoder
    private final double R = 3; // Wheel radius
    private final double N = 8192; // Encoder ticks per revolution, REV through bore encoder
    private final double cmPerTick = 2 * Math.PI * R / N;

    @Override
    public void init(State state) {
        /**
         * Initializes values
         */
        state.setValue("RobotX",0);
        state.setValue("RobotY",0);
        state.setValue("RobotHeading",0);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        /**
         * calculates the net movement since last call based on encoder movements
         */

        //gets delta ticks
        double dn1 = state.getValue("delta_left_ticks");
        double dn2 = state.getValue("delta_right_ticks");
        double dn3 = state.getValue("delta_back_ticks");

        //calculates movements in robot centric POV
        double rTheta = cmPerTick* (dn2-dn1) / L;
        double rX = cmPerTick* (dn1+dn2) / 2;
        double rY = cmPerTick *(dn3 - (dn2-dn1) * B / L);

        //Convert to field centric using matrix rotation
        double theta = state.getValue("RobotHeading") + (rTheta/2);
        double fX = state.getValue("RobotX") + rX * Math.cos(theta) - rY * Math.sin(theta);
        double fY = state.getValue("RobotY") + rX * Math.sin(theta) + rY * Math.cos(theta);
        double fH = state.getValue("RobotHeading") + rTheta;

        //set values
        state.setValue("RobotX", fX);
        state.setValue("RobotY", fY);
        state.setValue("RobotHeading", fH);
    }
}

