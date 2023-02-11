package team.techtigers.ftc.core.inputs;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import android.icu.text.IDNA;

import org.firstinspires.ftc.robotcore.internal.android.dx.io.OpcodeInfo;
import org.tinylog.Logger;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
//import team.techtigers.ftc.core.logging.TelemetryWriter;

/**
 * Finds the net displacement of the robot in a small frame of time based on encoder movement
 */
public class LocalizerInput implements IInput {
    private final double lateralDistance;
    private final double verticalDistance;
    private double prevX = 0;
    private double prevY = 0;
    private double prevVelocityX = 0;
    private double prevVelocityY = 0;
    private double prevTime = 0;
    private StateKeys velocityKeyX;
    private StateKeys velocityKeyY;
    private StateKeys accelerationKeyX;
    private StateKeys accelerationKeyY;
//    TelemetryWriter telemetryWriter;

    /**
     * Initializes values so that we don't get null values
     */
    public LocalizerInput(double lateralDistance, double verticalDistance) {
        this.lateralDistance = lateralDistance;
        this.verticalDistance = verticalDistance;
    }

    /**
     * Constructor that uses default distances
     */
    public LocalizerInput() {
        // TODO: Tune these values
        this(1, 1);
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

        state.setValue(StateKeys.ROBOT_X, 0);
        state.setValue(StateKeys.ROBOT_Y, 0);
        state.setValue(StateKeys.ROBOT_HEADING, 0);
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
        double theta = state.getValue(StateKeys.ROBOT_HEADING) + (rTheta / 2);
        double fX = state.getValue(StateKeys.ROBOT_X) + rX * Math.cos(theta) - rY * Math.sin(theta);
        double fY = state.getValue(StateKeys.ROBOT_Y) + rX * Math.sin(theta) + rY * Math.cos(theta);
        double fH = state.getValue(StateKeys.ROBOT_HEADING) + rTheta;
        fH = ((fH % 2*Math.PI) + 2*Math.PI) % 2*Math.PI;

        //set values
        state.setValue(StateKeys.ROBOT_X, fX);
        state.setValue(StateKeys.ROBOT_Y, fY);
        state.setValue(StateKeys.ROBOT_HEADING, fH);

        Logger.tag("Localization").info("{\"robotX\":" + fX + ", \"robotY\":" + fY + ", \"robotH\":" + fH + "}");

        if (this.velocityKeyX != null) {
            double currTime = state.getValue(StateKeys.TIME);
            double elapsedTime = currTime - this.prevTime;
            if (elapsedTime == 0) {
                return;
            }
            double currX = state.getValue(StateKeys.ROBOT_X);
            double currY = state.getValue(StateKeys.ROBOT_Y);

            double currVelocityX = (currX - this.prevX) / elapsedTime;
            double currVelocityY = (currY - this.prevY) / elapsedTime;

            state.setValue(this.velocityKeyX, currVelocityX);
            state.setValue(this.velocityKeyY, currVelocityY);

            this.prevX = currX;
            this.prevY = currY;
            this.prevTime = currTime;

            if (this.accelerationKeyX != null){
                double accelerationX =  (currVelocityX - prevVelocityX)/elapsedTime;
                double accelerationY = (currVelocityY - prevVelocityY)/elapsedTime;

                accelerationX = Double.isNaN(accelerationX) || Double.isInfinite(accelerationX) ? 0 : accelerationX;
                accelerationY = Double.isNaN(accelerationY) || Double.isInfinite(accelerationY) ? 0 : accelerationY;
                state.setValue(this.accelerationKeyX, accelerationX);
                state.setValue(this.accelerationKeyY, accelerationY);
                this.prevVelocityX = currVelocityX;
                this.prevVelocityY = currVelocityY;
            }

        }
    }
    /**
     * Enables the class to record the velocity of the robot
     * @param velocityKeyX the StateKey of the velocity for the robot
     * @return this so that it is stackable
     */
    public LocalizerInput captureVelocity(StateKeys velocityKeyX, StateKeys velocityKeyY){
        this.velocityKeyX = velocityKeyX;
        this.velocityKeyY = velocityKeyY;
        return this;
    }
    /**
     * Enables the class to record the acceleration of the robot
     * @param accelerationKeyX the StateKey of the acceleration for the robot
     * @return this so that it is stackable
     */
    public LocalizerInput captureAcceleration(StateKeys accelerationKeyX, StateKeys accelerationKeyY){
        this.accelerationKeyX = accelerationKeyX;
        this.accelerationKeyY = accelerationKeyY;
        return this;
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