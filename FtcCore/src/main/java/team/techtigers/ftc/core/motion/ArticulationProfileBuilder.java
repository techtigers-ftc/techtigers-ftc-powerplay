package team.techtigers.ftc.core.motion;

import java.util.HashMap;

import team.techtigers.ftc.core.ArticulationProfileBuilderException;

/**
 * Creates Articulation Profiles to perform tasks on the robot
 */
public class ArticulationProfileBuilder {
    private HashMap<String, IArticulationProfile> profiles;
    private final String[] keys = new String[] {
            // TODO: Add options for Articulation Profile keys
    };
    private final IArticulationProfile[] values = new IArticulationProfile[] {
            // TODO: Add options for Articulation Profiles
    };

    public ArticulationProfileBuilder() throws ArticulationProfileBuilderException {
        if (keys.length != values.length) {
            throw new ArticulationProfileBuilderException("Keys and Values don't have same length");
        }
        for (int count = 0; count < keys.length; count++) {
            profiles.put(keys[count], values[count]);
        }
    }

    public IArticulationProfile getProfile(String profile) throws ArticulationProfileBuilderException {
        if (!profiles.containsKey(profile)) {
            throw new ArticulationProfileBuilderException("Profile parameter doesn't exist");
        }

        return profiles.get(profile);
    }
}