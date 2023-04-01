package team.techtigers.ftc.core.debug;

import org.json.JSONObject;
import org.tinylog.Logger;

import java.io.IOException;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoWSD;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Handles all incoming websocket connection requests
 */
public class WebSocket extends NanoWSD.WebSocket {
    private State state;

    /**
     * Opens the websocket connection and initializes the clientList
     *
     * @param handshakeRequest connection request
     * @param state reference to state object
     */
    public WebSocket(NanoHTTPD.IHTTPSession handshakeRequest, State state) {
        super(handshakeRequest);
        this.state = state;
    }

    @Override
    protected void onPong(NanoWSD.WebSocketFrame pongFrame) {
    }

    @Override
    protected void onMessage(NanoWSD.WebSocketFrame messageFrame) {
        try {

            if(!messageFrame.getTextPayload().equals("ping")) {
                System.out.println(messageFrame.getTextPayload());
                JSONObject message = new JSONObject(messageFrame.getTextPayload());
                double param1 = message.getJSONObject("message").getDouble("param1");
                double param2 = message.getJSONObject("message").getDouble("param2");
                double param3 = message.getJSONObject("message").getDouble("param3");
                double param4 = message.getJSONObject("message").getDouble("param4");
                state.setValue(StateKeys.TUNER_PARAM_1,param1);
                state.setValue(StateKeys.TUNER_PARAM_2,param2);
                state.setValue(StateKeys.TUNER_PARAM_3,param2);
                state.setValue(StateKeys.TUNER_PARAM_4,param2);
                System.out.println("Statekeys param1 " + state.getValue(StateKeys.TUNER_PARAM_1));
                this.send("{\"result\": \"Connected\"}");

            }else{
                try {
                    String robotXString = String.valueOf(state.getValue(StateKeys.ROBOT_X));
                    String robotYString = String.valueOf(state.getValue(StateKeys.ROBOT_Y));
                    String robotHString = String.valueOf(state.getValue(StateKeys.ROBOT_HEADING));
                    System.out.println("{tag: \"Localization\", robotX: \"" + robotXString + "\", robotY: \"" + robotYString + "\", robotH: \"" + robotHString + "\"}");
                    this.send("{\"tag\": \"localization\", \"message\": {\"robotX\": " + robotXString +  ", \"robotY\": " + robotYString + ", \"robotH\": " + robotHString + "}}");
                    this.send(String.valueOf(DebugValues.getJson()));
                } catch ( StatePropertyNotFoundException | IOException e) {
                    e.printStackTrace();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onOpen() {
        System.out.println("Websocket opened");
        try {
            state.setValue(StateKeys.ROBOT_X,state.getValue(StateKeys.TUNER_PARAM_1));
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }
        state.setValue(StateKeys.ROBOT_Y,100);
        state.setValue(StateKeys.ROBOT_HEADING,80);


    }

    @Override
    protected void onClose(NanoWSD.WebSocketFrame.CloseCode code, String reason,
                           boolean initiatedByRemote) {
        System.out.printf("Websocket closed: %s (%d)\n", code.name(), code.getValue());
    }

    @Override
    protected void onException(IOException e) {
        e.printStackTrace();
    }
}

