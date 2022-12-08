package team.techtigers.ftc.core.motion;

import team.techtigers.ftc.core.State;

public class PointToPointDrive {
    double xVector;
    double yVector;
    State state;

    /**
     * Construct a point to point drive using vectors
     * @param xVector The change in X
     * @param yVector The change in Y
     */
    public PointToPointDrive(double xVector,double yVector) {
        this.xVector = xVector;
        this.yVector = yVector;
    }

    /**
     * Set the state in the class
     * @param state The state
     */
    public void init(State state) {
        this.state = state;
    }

    public void update() {

    }
}
