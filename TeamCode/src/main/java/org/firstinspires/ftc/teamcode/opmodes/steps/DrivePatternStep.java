package org.firstinspires.ftc.teamcode.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonTurnStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

public class DrivePatternStep implements IStep {
    private final StateKeys key;
    private IStep step;
    private final String config;

    public DrivePatternStep(StateKeys key, IStep step, String config) {
        this.key = key;
        this.step = step;
        this.config = config;
    }

    private IStep moveOnPattern(int patternNum){
        switch (patternNum){
            case 1:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(1000,300,0)
                });

            case 2:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(1000,300,0),
                        new DeadReckonTurnStep(1000,300)
                });

            case 3:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(1000,300,0),
                        new DeadReckonTurnStep(1000,300),
                        new DeadReckonDriveStep(1000,-300,0)
                });

            default:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(0,0,0),
                });


        }
    }

    @Override
    public void init(State state) {
        try {
            step = moveOnPattern((int) state.getValue(key));
        } catch (StatePropertyNotFoundException e) {
            throw new IllegalArgumentException("Key is not set in ParkingStep");
        }
        step.init(state);
    }


    @Override
    public void update(State state) {
            step.update(state);
    }

    @Override
    public boolean isFinished() {
        return step.isFinished();
    }
}
