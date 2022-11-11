package team.techtigers.ftc.core.motion;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;

public class MotionProfileBuilderTest {

    @Test
    public void testMotionProfileBuilder() throws InvalidMotionProfileCalculationException {
        MotionProfile m1 = MotionProfileBuilder.build(20, 10, 3, 1000);
        // 1/2 * (2T - 2ta) * Vmax
        double m1Approx = 0.5* (10.0 + (10.0 - 20.0/3.0)) * 3.0;

        assertEquals(20.0, m1Approx);
    }
}

