package team.techtigers.ftc.core.motion;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MotionProfileBuilderTest {
    double simpsonApproximation(MotionProfile m, double scale) {
        double t = 0;
        double integrated = 0;
        double midpointRule;
        double trapRule;
        double simpsonApproximation;
        while (t < m.duration - scale) {
            midpointRule = scale * m.getMotionState(t + scale / 2).velocity;
            trapRule = scale * (m.getMotionState(t).velocity + m.getMotionState(t + scale).velocity) / 2;
            simpsonApproximation = (2 * midpointRule + trapRule) / 3;
            integrated += simpsonApproximation;
            t += scale;
        }
        return integrated;
    }

    @Test
    public void testMotionProfileBuilder() {
        MotionProfileBuilder m1 = new MotionProfileBuilder(200, 300, 200, 1000, 50);
        // to prove that motion profile is "good enough"
        assertTrue(Math.abs((this.simpsonApproximation(m1.build(), 0.001)) - 200) < 3);
    }
}

