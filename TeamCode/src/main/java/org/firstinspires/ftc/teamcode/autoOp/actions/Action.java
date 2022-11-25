package org.firstinspires.ftc.teamcode.autoOp.actions;

import team.techtigers.ftc.core.State;

public interface Action {

    // sets the relevant values in state for subprocessors to access
    void setStateValues(State state);

    // end condition for each action: could be time, position, etc.
    boolean ended();
}
