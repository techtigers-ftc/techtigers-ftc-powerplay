package team.techtigers.ftc.core.debug;

import java.io.IOException;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoWSD;

public class WebSocket extends NanoWSD.WebSocket {
    NanoHTTPD.IHTTPSession httpSession;
    UserList userList;
    User user;

    public WebSocket(NanoHTTPD.IHTTPSession handshakeRequest, UserList userlist) {
        super(handshakeRequest);
        this.userList = userlist;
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
        user = new User();
        user.webSocket = this;
        userList.addUser(user);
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

