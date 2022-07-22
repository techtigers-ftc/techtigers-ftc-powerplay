package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.MechanumDriver;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class CommandCentral extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        Commander driveCommander = new Commander(new State());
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
