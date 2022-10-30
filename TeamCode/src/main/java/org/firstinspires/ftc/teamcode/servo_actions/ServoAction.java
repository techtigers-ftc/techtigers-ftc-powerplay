package org.firstinspires.ftc.teamcode.servo_actions;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.IOutput;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * allows a servo to reach a final position in a set ammout of time
 */
public class ServoAction implements IAction, IOutput {
    private Servo servo;
    private double linkSize;
    private double initialServoPos;
    private long duration;
    private ElapsedTime time;
    private double currentLink;
    private double actualDistance;
    private double expectedServoPos;
    private boolean isFinished;

    private final double INTERVAL = 25;

    /**
     * Initializes all values as well as throws exeptions for invalid inputs
     * @param servo Servo object
     * @param expectedServoPos servo final position
     * @param duration time for the servo to move over
     */

    public ServoAction(Servo servo, double expectedServoPos, long duration) {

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
        this.servo = servo;
        this.duration = (int) (INTERVAL * (int) (duration / INTERVAL));

        this.time = new ElapsedTime();
        this.currentLink = 1;
        this.isFinished = false;
    }

    @Override
    public void start(){
        this.time.reset();
        this.initialServoPos = this.servo.getPosition();
        this.actualDistance = this.expectedServoPos - this.initialServoPos;
        this.linkSize = actualDistance / (this.duration / INTERVAL);
    }

    @Override
    public void update() {
        if (this.time.milliseconds() >= (INTERVAL * this.currentLink)) {
            this.currentLink++;
        }
        this.servo.setPosition(this.initialServoPos + (this.currentLink * this.linkSize));
        this.isFinished = this.time.milliseconds() >= this.duration;

        if (this.isFinished) {
            this.servo.setPosition(expectedServoPos);
        }
    }

    @Override
    public boolean isFinished() {
        return this.isFinished;
    }

    /**
     * Makes a physical part robot move
     *
     * @param instructions The instruction set
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(Object instructions) throws StatePropertyNotFoundException {
        if (this.time.milliseconds() >= (INTERVAL * this.currentLink)) {
            this.currentLink++;
        }
        this.servo.setPosition(this.initialServoPos + (this.currentLink * this.linkSize));
        this.isFinished = this.time.milliseconds() >= this.duration;

        if (this.isFinished) {
            this.servo.setPosition(expectedServoPos);
        }
    }
}
