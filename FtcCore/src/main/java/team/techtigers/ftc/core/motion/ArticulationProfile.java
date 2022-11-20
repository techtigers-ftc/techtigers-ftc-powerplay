package team.techtigers.ftc.core.motion;

import java.util.HashMap;

/**
 * Articulates the arm by calculating servo positions for each joint
 */
public class ArticulationProfile {
    private IServoAction servoAction;
    private HashMap<String, Double> outputPowers;

    /**
     * Initializes output powers
     * @param servoAction array of actions for the robot to complete
     */
    public ArticulationProfile(IServoAction servoAction){
        this.servoAction = servoAction;
        this.outputPowers = new HashMap<String, Double>();
    }

    /**
     * Gets the output powers for the robot
     * @param time current time in the timer
     * @return Hashmap of the current servo and motor positions
     */
    public HashMap<String,Double> getOutputPowers(double time){
        servoAction.update(time, outputPowers);
        return outputPowers;
    }

    public double getDuration(){
        return servoAction.getDuration();
    }
}
