package team.techtigers.ftc.core.debug;

import android.os.Build;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import fi.iki.elonen.NanoHTTPD;
import team.techtigers.ftc.core.logging.LogBuffer;

import static java.lang.Math.max;

/**
 * Web Server that provides access to logs and allows setting of runtime parameters
 */
public class DebugServer extends NanoHTTPD {
    private static final int PORT = 8888;

    /**
     * Initializes HTTP server running on a default port
     */
    public DebugServer() {
        super(PORT);
    }

    /**
     * Starts the server
     *
     * @param args Arguments passed to the server
     */
    public void start(String[] args) {
        try {
            if (!this.isAlive()) {
                start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("\nRunning! Point your browsers to http://localhost:8080/ \n");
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
    public Response serve(IHTTPSession session) {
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
