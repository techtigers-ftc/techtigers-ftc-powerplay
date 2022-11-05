package team.techtigers.ftc.core.debug;

import java.io.IOException;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoWSD;
import team.techtigers.ftc.core.State;

/**
 * Handles all incoming websocket connection requests
 */
public class WebSocket extends NanoWSD.WebSocket {
    NanoHTTPD.IHTTPSession httpSession;
    ClientList clientList;
    Client client;
    State state;
    UserDataHandler userDataHandler = new UserDataHandler();

    /**
     * Opens the websocket connection and initializes the clientList
     *
     * @param handshakeRequest connection request
     * @param clientList       list of open connections
     */
    public WebSocket(NanoHTTPD.IHTTPSession handshakeRequest, ClientList clientList, State state) {
        super(handshakeRequest);
        this.clientList = clientList;
        this.httpSession = handshakeRequest;
        this.state = state;
    }

    @Override
    protected void onPong(NanoWSD.WebSocketFrame pongFrame) {
        System.out.println("onpong ");
    }

    @Override
    protected void onMessage(NanoWSD.WebSocketFrame messageFrame) {
        userDataHandler.updateState(messageFrame.getTextPayload(), state);

    }

    @Override
    protected void onOpen() {
        System.out.println("socket opened");
        client = new Client();
        client.webSocket = this;
        clientList.addUser(client);
    }

    @Override
    protected void onClose(NanoWSD.WebSocketFrame.CloseCode code, String reason,
                           boolean initiatedByRemote) {
        System.out.println("connection closed");
    }

    @Override
    protected void onException(IOException e) {
        System.out.println("exception thrown");
        e.printStackTrace();
    }
}

