package org.firstinspires.ftc.teamcode.servo_actions;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.HashMap;

import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * allows a servo to reach a final position in a set ammout of time
 */
public class ServoAction implements IAction {
    private Servo servo;
    private double linkSize;
    private double initialServoPos;
    private long duration;
    private ElapsedTime time;
    private double currentLink;
    private double actualDistance;
    private double expectedServoPos;
    private boolean isFinished;
    private double currentExpectedPosition;

    private HashMap<String, Double> outputPowers;
    String key;

    private final double INTERVAL = 25;

    /**
     * Initializes all values as well as throws exeptions for invalid inputs
     * @param expectedServoPos servo final position
     * @param duration time for the servo to move over
     */

    public ServoAction(double expectedServoPos, long duration, double initialServoPos, HashMap<String, Double> outputPowers, String key) {

        if (servo == null) {
            throw new IllegalArgumentException("Invalid servo (arg #1)");
        }
        if (duration < 0) {
            throw new IllegalArgumentException("Invalid duration (arg #3)");
        }
        if (expectedServoPos > 1 || expectedServoPos < 0) {
            throw new IllegalArgumentException("Invalid position (arg #2)");
        }

        this.expectedServoPos = expectedServoPos;
        this.initialServoPos = initialServoPos;
        this.duration = (int) (INTERVAL * (int) (duration / INTERVAL));

        this.time = new ElapsedTime();
        this.currentLink = 1;
        this.isFinished = false;
        this.outputPowers = outputPowers;
        this.key = key;
    }

    @Override
    public void start(){
        this.time.reset();
        this.actualDistance = this.expectedServoPos - this.initialServoPos;
        this.linkSize = actualDistance / (this.duration / INTERVAL);
    }

    @Override
    public void update() {
        if (this.time.milliseconds() >= (INTERVAL * this.currentLink)) {
            this.currentLink++;
        }
        this.currentExpectedPosition = this.initialServoPos + (this.currentLink * this.linkSize);
        this.isFinished = this.time.milliseconds() >= this.duration;

        if (this.isFinished) {
            currentExpectedPosition = expectedServoPos;
        }

        outputPowers.put(key, currentExpectedPosition);
    }

    /**
     * Returns whether the motor or servo is done with the action
     *
     * @return if the servo has finished going to its position
     */
    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
