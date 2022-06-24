package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Finds the net displacement of the robot in a small frame of time based on encoder movement
 */
public class Localizer implements IInput {
    private double lateralDistance;
    private double verticalDistance;
    private double radius;
    private double encoderTicks;
    private double cmPerTick;

    /**
     * Initializes values so that we don't get nulls
     */

    public Localizer(double lateralDistance, double verticalDistance){
        this.lateralDistance = lateralDistance;
        this.verticalDistance = verticalDistance;
    }

    /**
     * Constructor that uses default distances
     */
    public Localizer(){
        this(1,1);
    }

    /**
     * Initialzes the values so that we dont get an arg not found error
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        if (state == null){
            throw new IllegalArgumentException("state is null");
        }

        state.setValue("RobotX",0);
        state.setValue("RobotY",0);
        state.setValue("RobotHeading",0);
    }

    /**
     * Calculates the net movement since last call based on encoder movements
     *
     * @param state The object that holds the current state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {

        if (state == null){
            throw new IllegalArgumentException("state is null");
        }

        //gets delta distance
        double dn1 = state.getValue("delta_left_dist");
        double dn2 = state.getValue("delta_right_dist");
        double dn3 = state.getValue("delta_back_dist");

        //calculates movements in robot centric POV
        double rTheta = (dn2-dn1) / lateralDistance;
        double rX = (dn1+dn2) / 2;
        double rY = (dn3 - (dn2-dn1) * verticalDistance / lateralDistance);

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

