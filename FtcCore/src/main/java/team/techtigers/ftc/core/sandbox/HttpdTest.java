package team.techtigers.ftc.core.sandbox;

import android.print.PrintAttributes;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Map;

import fi.iki.elonen.NanoHTTPD;
// NOTE: If you're using NanoHTTPD >= 3.0.0 the namespace is different,
//       instead of the above import use the following:
// import org.nanohttpd.NanoHTTPD;

public class HttpdTest extends NanoHTTPD {
    private String[] logMessages;

    public HttpdTest() throws IOException {
        super(8080);
        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("\nRunning! Point your browsers to http://localhost:8080/ \n");

        this.logMessages = new String[]{
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
                createMessage().toString(),
        };
    }

    private String createMessage() {
        JSONObject logMessage = new JSONObject();


        try {
            logMessage.put("level", "INFO");
            logMessage.put("tag", "Localizer");
            logMessage.put("message", "robot position");
            logMessage.put("x", Math.random());
            logMessage.put("y", Math.random());
            logMessage.put("theta", Math.random());
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return logMessage.toString();

//        return "test";
    }

    public static void main(String[] args) {
        try {
            new HttpdTest();
        } catch (IOException ioe) {
            System.err.println("Couldn't start server:\n" + ioe);
        }
    }

    @Override
    public Response serve(IHTTPSession session) {
        String msg = "{ \"messages\": [";

        for (String message : logMessages) {
            msg += message + ",";

        }
        msg += createMessage().toString();
        msg += "]}";
        Response resp = newFixedLengthResponse(msg);
        resp.addHeader("content-type", "application/json");
        return resp;
    }
}
