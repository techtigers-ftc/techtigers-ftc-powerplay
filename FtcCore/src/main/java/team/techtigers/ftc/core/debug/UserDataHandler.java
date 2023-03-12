package team.techtigers.ftc.core.debug;

import android.icu.lang.UScript;

import org.json.JSONException;
import org.json.JSONObject;
import org.tinylog.Logger;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.logging.TelemetryWriter;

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
            state.setValue(StateKeys.TUNER_PARAM_1, Double.parseDouble(message));
            Logger.tag("telemetry").debug("State Updated");

    } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
