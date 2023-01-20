package team.techtigers.ftc.core.debug;

import android.icu.lang.UScript;

import org.json.JSONException;
import org.json.JSONObject;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

/**
 * Parses message from client
 */
public class UserDataHandler {

    /**
     * Updates the state object
     * @param message The message from the client
     * @param state The state object
     */
    public void updateState(String message, State state){
        try {
            JSONObject obj = new JSONObject(message);
            switch (obj.getString("name")){

                case "drive":
                    System.out.println(Integer.parseInt(obj.getString("p")));
                    state.setValue(StateKeys.DRIVE_P, Integer.parseInt(obj.getString("param1")));
                    state.setValue(StateKeys.DRIVE_I, Integer.parseInt(obj.getString("param2")));
                    state.setValue(StateKeys.DRIVE_D, Integer.parseInt(obj.getString("param3")));

                    switch(obj.getString("drivePattern")){
                        case "Forward Drive Only":
                            state.setValue(StateKeys.DRIVE_PATTERN, 1);
                            break;
                        case "Forward Drive + 360 degree turn":
                            state.setValue(StateKeys.DRIVE_PATTERN, 2);
                        case "Forward Drive + 360 degree turn + Backwards drive":
                            state.setValue(StateKeys.DRIVE_PATTERN,3);
                    }
                    break;

                case "opmodePause":
                    state.setValue(StateKeys.OPMODE_PAUSE, Integer.parseInt(obj.getString("pause")));
                    break;

                case "opmodeRun":
                   state.setValue(StateKeys.OPMODE_RUN, Integer.parseInt(obj.getString("run")));
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
