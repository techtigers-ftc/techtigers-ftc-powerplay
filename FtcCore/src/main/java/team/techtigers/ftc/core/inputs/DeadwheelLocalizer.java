package team.techtigers.ftc.core.inputs;

import org.tinylog.Logger;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
//import team.techtigers.ftc.core.logging.TelemetryWriter;

/**
 * Finds the net displacement of the robot in a small frame of time based on encoder movement
 */
public class DeadwheelLocalizer implements IInput {
    private final double lateralDistance;
    private final double verticalDistance;
    double initialX;
    double initialY;
    double initalHeading;

//    TelemetryWriter telemetryWriter;

    /**
     * Initializes values so that we don't get null values
     */
    public DeadwheelLocalizer(double lateralDistance, double verticalDistance, double initialX, double initialY, double initalHeading) {
        this.lateralDistance = lateralDistance;
        this.verticalDistance = verticalDistance;
        this.initalHeading = initalHeading;
        this.initialX = initialX;
        this.initialY = initialY;
    }

    /**
     * Constructor that uses default distances
     */
    public DeadwheelLocalizer() {
        // TODO: Tune these values
        this(1, 1, 0,0,0);
    }

    /**
     * Initializes the values so that we dont get an arg not found error
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        if (state == null) {
            throw new IllegalArgumentException("State is null");
        }

        state.setValue(StateKeys.DEADWHEEL_ROBOT_X, initialX);
        state.setValue(StateKeys.DEADWHEEL_ROBOT_Y, initialY);
        state.setValue(StateKeys.DEADWHEEL_ROBOT_HEADING, initalHeading);
    }

    /**
     * Calculates the net movement since last call based on encoder movements
     *
     * @param state The object that holds the current state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {

        if (state == null) {
            throw new IllegalArgumentException("State is null");
        }

        //gets delta distance
        double dn1 = state.getValue(StateKeys.DELTA_LEFT_DIST);
        double dn2 = -state.getValue(StateKeys.DELTA_RIGHT_DIST);
        double dn3 = state.getValue(StateKeys.DELTA_BACK_DIST);

        //calculates movements in robot centric POV
        double rTheta = (dn2 - dn1) / lateralDistance;
//        double rTheta = 0;
        double rX = (dn1 + dn2) / 2;
        double rY = (dn3 - (dn2 - dn1) * verticalDistance / lateralDistance);

        //Convert to field centric using matrix rotation
        double theta = state.getValue(StateKeys.DEADWHEEL_ROBOT_HEADING) + (rTheta / 2);
        double fX = state.getValue(StateKeys.DEADWHEEL_ROBOT_X) + rX * Math.cos(theta) - rY * Math.sin(theta);
        double fY = state.getValue(StateKeys.DEADWHEEL_ROBOT_Y) - (rX * Math.sin(theta) + rY * Math.cos(theta));
        double fH = state.getValue(StateKeys.DEADWHEEL_ROBOT_HEADING) + rTheta;

        if (fH > 0){
            fH = fH %-180;
        } else {
            fH = fH % 180;
        }
        //set values
        state.setValue(StateKeys.DEADWHEEL_ROBOT_X, fX);
        state.setValue(StateKeys.DEADWHEEL_ROBOT_Y, fY);
        state.setValue(StateKeys.DEADWHEEL_ROBOT_HEADING, fH);

        Logger.tag("Localization").info("{\"robotX\":" + fX + ", \"robotY\":" + fY + ", \"robotH\":" + fH + "}");
    }


    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        return;
    }
}