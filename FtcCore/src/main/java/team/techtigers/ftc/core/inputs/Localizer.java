package team.techtigers.ftc.core.inputs;

import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Finds the net displacement of the robot in a small frame of time based on encoder movement
 */
public class Localizer implements IInput {
    private double lateralDistance;
    private double verticalDistance;
    private TaggedLogger logger;

    /**
     * Initializes values so that we don't get nulls
     */
    public Localizer(double lateralDistance, double verticalDistance){
        this.lateralDistance = lateralDistance;
        this.verticalDistance = verticalDistance;
        this.logger = Logger.tag("Localization");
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

        state.setValue(StateKeys.ROBOT_X,0);
        state.setValue(StateKeys.ROBOT_Y,0);
        state.setValue(StateKeys.ROBOT_HEADING,0);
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
        double dn1 = state.getValue(StateKeys.ENCODER_X_1);
        double dn2 = state.getValue(StateKeys.ENCODER_X_2);
        double dn3 = state.getValue(StateKeys.ENCODER_Y);

        //calculates movements in robot centric POV
        double rTheta = (dn2-dn1) / lateralDistance;
        double rX = (dn1+dn2) / 2;
        double rY = (dn3 - (dn2-dn1) * verticalDistance / lateralDistance);

        //Convert to field centric using matrix rotation
        double theta = state.getValue(StateKeys.ROBOT_HEADING) + (rTheta/2);
        double fX = state.getValue(StateKeys.ROBOT_X) + rX * Math.cos(theta) - rY * Math.sin(theta);
        double fY = state.getValue(StateKeys.ROBOT_Y) + rX * Math.sin(theta) + rY * Math.cos(theta);
        double fH = state.getValue(StateKeys.ROBOT_HEADING) + rTheta;

        //set values
        state.setValue(StateKeys.ROBOT_X, fX);
        state.setValue(StateKeys.ROBOT_Y, fY);
        state.setValue(StateKeys.ROBOT_HEADING, fH);
        logger.info("{\"robotX\":" + fX + ", \"robotY\":" + fY + ", \"robotY\":"+ fH + "}");


    }
}

