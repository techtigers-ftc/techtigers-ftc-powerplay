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

                case "slide":
                    System.out.println(Integer.parseInt(obj.getString("p")));
//                    state.setValue(StateKeys.DEBUG_SLIDE_KP, Integer.parseInt(obj.getString("p")));
//                    state.setValue(StateKeys.DEBUG_SLIDE_KI, Integer.parseInt(obj.getString("i")));
//                    state.setValue(StateKeys.DEBUG_SLIDE_KD, Integer.parseInt(obj.getString("d")));
                    break;

                case "opmodePause":
//                    state.setValue(StateKeys.DEBUG_SLIDE_PAUSE, Integer.parseInt(obj.getString("pause")));
                    break;

                case "opmodeRun":
//                    state.setValue(StateKeys.DEBUG_SLIDE_RUN, Integer.parseInt(obj.getString("run")));
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
