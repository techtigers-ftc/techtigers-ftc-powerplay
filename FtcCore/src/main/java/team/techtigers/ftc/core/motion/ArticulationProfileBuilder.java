package team.techtigers.ftc.core.motion;

import java.util.HashMap;

import team.techtigers.ftc.core.ArticulationProfileBuilderException;

/**
 * Creates Articulation Profiles to perform tasks on the robot
 */
public class ArticulationProfileBuilder {
    private HashMap<String, ArticulationProfile> profiles;
    private final String[] keys = new String[] {
            "testAction",
            "default"
    };
    private final ArticulationProfile[] values = new ArticulationProfile[] {
            new ArticulationProfile(
                    new SerialAction( new IServoAction[]{
                            new ServoAction(0.5,5000, "rotation"),
                            new ParallelAction( new IServoAction[]{
                                    new ServoAction(0.5, 2000, "base"),
                                    new ServoAction(-0.5, 2000, "claw"),
                                    new ServoAction(0.5, 2000, "joint"),
                            }),

                    })),

            new ArticulationProfile(
                    new SerialAction(
                        new IServoAction[]{
                                new ServoAction(0, 200, "base"),
                                new ServoAction(0, 200, "claw"),
                                new ServoAction(0, 200, "rotation"),
                                new ServoAction(0, 200, "joint")

                        }))
    };

    public ArticulationProfileBuilder() throws ArticulationProfileBuilderException {
        if (keys.length != values.length) {
            throw new ArticulationProfileBuilderException("Keys and Values don't have same length");
        }
        for (int count = 0; count < keys.length; count++) {
            profiles.put(keys[count], values[count]);
        }
    }

    public ArticulationProfile getProfile(String profile) throws ArticulationProfileBuilderException {
        if (!profiles.containsKey(profile)) {
            throw new ArticulationProfileBuilderException("Profile parameter doesn't exist");
        }

        return profiles.get(profile);
    }
}