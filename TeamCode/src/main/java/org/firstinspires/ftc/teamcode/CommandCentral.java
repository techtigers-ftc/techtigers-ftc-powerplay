package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.MechanumDriver;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * This is the base OpMode that will run
 */
public class CommandCentral extends LinearOpMode {

    /**
     * This function actually runs the OpMode, initializes the needed classes (the Commander, the Driver, etc.), and attaches Observers to the Subject
     * @throws InterruptedException
     */
    @Override
    public void runOpMode() throws InterruptedException {
        Maestro driveCommander = new Maestro(new State());
        MechanumDriver driver = new MechanumDriver();
        driveCommander.attach(driver);

        while(opModeIsActive()){
            try {
                driveCommander.notifyObservers();
            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }
        }
    }
}
