package team.techtigers.ftc.core.debug;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoWSD;
import team.techtigers.ftc.core.logging.LogBuffer;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.logging.TelemetryWriter;
//import team.techtigers.ftc.core.logging.TelemetryWriter;

import static java.lang.Math.max;

import org.tinylog.Logger;

/**
 * Web Server that provides access to logs and allows setting of runtime parameters
 */
public class DebugServer extends NanoWSD implements Observer {
    private static final int PORT = 8888;
    ClientList clientList;
    team.techtigers.ftc.core.State state;
   TelemetryWriter telemetryWriter;
    HashMap<String,String> writerProperties= new HashMap<String,String>();


    /**
     * Initializes HTTP server running on a default port
     */
    public DebugServer(team.techtigers.ftc.core.State state) {
        super(PORT);
        clientList = new ClientList();
        LogBuffer.getInstance().addObserver(this);
        this.state = state;
        this.writerProperties.put("telemetryWriter","telemetry");
        this.writerProperties.put("telemetryWriter.format","{date: HH:mm:ss.SSS},{level},{tag},{message}");
        this.writerProperties.put("telemetryWriter.level","debug");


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
     *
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
        return new team.techtigers.ftc.core.debug.WebSocket(handshake, clientList, state);

    }

    @Override
    public Response serve(IHTTPSession session) {

        if (session.getUri().startsWith("/logs")) {
            return returnLogs(session);
        } else if (session.getUri().startsWith("/log-stream")) {
            return super.serve(session);
        }
        return newFixedLengthResponse(Response.Status.NOT_FOUND, "text/html", "Not found");
    }

    /**
     * Function used to test logs in the log buffer
     * @param session The HTTP session
     * @return The logs
     */
    private Response returnLogs(IHTTPSession session) {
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

    @Override
    public void update(Observable observable, Object o) {
        try {
            clientList.sendToAll((String) o);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

