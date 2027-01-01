package org.firstinspires.ftc.teamcode.inputs;

import java.util.ArrayList;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class TuningRunResult {

    private ArrayList<Result> results;

    private class Result {
        public final double heading;
        public final double distance;

        public Result(double heading, double distance) {
            this.heading = heading;
            this.distance = distance;
        }
    }


    public TuningRunResult() {
        this.results = new ArrayList<>();
    }

    public void captureEncoderDiffResults(State state, double dist) throws StatePropertyNotFoundException {
        Result result = new Result(
                Math.toDegrees(state.getValue(StateKeys.ROBOT_HEADING)),
                dist
        );
        this.results.add(result);
    }

    public void captureLateralDistResults(State state) throws StatePropertyNotFoundException {
        Result result = new Result(
                Math.toDegrees(state.getValue(StateKeys.ROBOT_HEADING))-360,
                360
        );
        this.results.add(result);
    }

    public double calculateGainFactor() {
        if (results.size() == 0) {
            return 0;
        }
        double totalHeading = 0;
        double totalDistance = 0;

        for(Result result : results) {
            totalHeading += result.heading;
            totalDistance += result.distance;
        }
        double averageHeading = totalHeading/results.size();
        double averageDistance = totalDistance/results.size();

        System.out.println("Stuff: " + averageHeading + ", " + averageDistance);

        return averageDistance>0? averageHeading/averageDistance: 0;
    }

    /**
     * @return The number of tests that have been run
     */
    public int getResultCount() {
        return results.size();
    }
}
