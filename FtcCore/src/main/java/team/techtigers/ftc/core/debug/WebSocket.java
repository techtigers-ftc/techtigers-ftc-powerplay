package team.techtigers.ftc.core.debug;

import java.io.IOException;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoWSD;

/**
 * Handles all incoming websocket connection requests
 */
public class WebSocket extends NanoWSD.WebSocket {
    NanoHTTPD.IHTTPSession httpSession;
    ClientList clientList;
    Client client;

    /**
     * Opens the websocket connection and initializes the clientList
     * @param handshakeRequest connection request
     * @param clientList list of open connections
     */
    public WebSocket(NanoHTTPD.IHTTPSession handshakeRequest, ClientList clientList) {
        super(handshakeRequest);
        this.clientList = clientList;
        this.httpSession = handshakeRequest;



    }

    @Override
    protected void onPong(NanoWSD.WebSocketFrame pongFrame) {
        System.out.println("onpong ");
    }

    @Override
    protected void onMessage(NanoWSD.WebSocketFrame messageFrame) {
        System.out.println("message received");
        System.out.println(messageFrame.getTextPayload());
        try {
            this.send("---------- HI ----------------");
        } catch (IOException e) {
            e.printStackTrace();
        }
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

