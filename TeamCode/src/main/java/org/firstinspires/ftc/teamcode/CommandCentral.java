package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.MecanumDriver;

import team.techtigers.ftc.core.InstructionPropertyNotFoundException;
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
    public void runOpMode() throws InterruptedException { // add throws InstructionPropertyNotFoundException
        Maestro driveCommander = new Maestro(new State());
        MecanumDriver driver = new MecanumDriver();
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
