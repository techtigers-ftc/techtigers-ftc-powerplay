package team.techtigers.ftc.core.debug;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoWSD;
import team.techtigers.ftc.core.inputs.Localizer;
import team.techtigers.ftc.core.logging.LogBuffer;
import static java.lang.Math.max;
import org.tinylog.Logger;

/**
 * Web Server that provides access to logs and allows setting of runtime parameters
 */
public class DebugServer extends NanoWSD {
    private static final int PORT = 8888;

    /**
     * Initializes HTTP server running on a default port
     */
    public DebugServer() {
        super(PORT);
    }

    /**
     * Starts the server
     */
    public void start() {
        try {
            if (!this.isAlive()) {
                start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns an integer from a string, and returns -1 if invalid
     * @param value Value that will be converted
     * @return The correct integer, or -1 if invalid
     */
    private int getInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @Override
    protected WebSocket openWebSocket(IHTTPSession handshake) {
        System.out.println("opening websocket");

        return new Ws(handshake);
    }

    @Override
    public Response serve(IHTTPSession session) {

        if (session.getUri().startsWith("/logs")){
            return returnLogs(session);
        } else if (session.getUri().startsWith("/log-stream")){
            return super.serve(session);
        }
        return newFixedLengthResponse(Response.Status.NOT_FOUND, "text/html", "Not found");
    }

    private Response returnLogs(IHTTPSession session){
        LogBuffer buffer = LogBuffer.getInstance();
        Map<String, List<String>> params = session.getParameters();
        int startIndex = 0;
        int count = 20;

        if (params.containsKey("startIndex")) {
            startIndex = getInt(params.get("startIndex").get(0));
        }

        if (params.containsKey("count")) {
            count = getInt(params.get("count").get(0));
        }

        startIndex = max(startIndex, 0);

        String[] logs = (count < 0) ? buffer.read(startIndex) : buffer.read(startIndex, count);

        StringBuilder message = new StringBuilder();
        message.append("{ results :[ ");
        for (int index = 0; index < logs.length; index++) {
            message.append(logs[index]);
            if (index < logs.length - 1) {
                message.append(",");
            }
        }
        message.append("]}");

        Response response = newFixedLengthResponse(message.toString());
        response.addHeader("Content-Type", "application/json");
        return response;
    }
}

class Ws extends NanoWSD.WebSocket {
    NanoHTTPD.IHTTPSession httpSession;

    public Ws(NanoHTTPD.IHTTPSession handshakeRequest) {
        super(handshakeRequest);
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
