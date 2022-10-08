package team.techtigers.ftc.core.debug;

import java.io.IOException;
import java.util.Vector;

import fi.iki.elonen.NanoWSD;

/**
 * Keeps track of all open connections and gives the ability to easily send data to each open
 * connection
 */
public class ClientList {

    Vector<Client> list;

    /**
     * Initializes the list of open connections
     */
    public ClientList() {
        list = new Vector<Client>();
    }

    /**
     * Adds a user to the client list
     *
     * @param client Websocket connection
     */
    public void addUser(Client client) {
        list.add(client);
    }

    /**
     * Removes a user from the client list
     *
     * @param client Websocket connection
     */
    public void removeUser(Client client) {
        list.remove(client);
    }

    /**
     * Gives the amount of open connections at any time
     *
     * @return amount of open connections
     */
    public int userCount() {
        return list.size();
    }

    /**
     * Sends some text to all open websocket connections
     *
     * @param str Text data that will be sent to open connections
     */
    public void sendToAll(String str) {
        for (int i = 0; i < list.size(); i++) {
            Client client = list.get(i);
            NanoWSD.WebSocket ws = client.webSocket;
            if (ws != null) {
                try {
                    ws.send(str);
                } catch (IOException e) {
                    System.out.println("sending error.....");
                    try {
                        ws.close(NanoWSD.WebSocketFrame.CloseCode.InvalidFramePayloadData, "reqrement", false);
                    } catch (IOException e1) {
                        removeUser(client);
                    }
                }
            }
        }
    }

    /**
     * Disconnects all open websocket connections
     */
    public void disconnectAll() {
        for (int i = 0; i < list.size(); i++) {
            Client client = list.get(i);
            NanoWSD.WebSocket ws = client.webSocket;
            if (ws != null) {
                try {
                    ws.close(NanoWSD.WebSocketFrame.CloseCode.InvalidFramePayloadData, "reqrement", false);
                } catch (IOException e) {
                    removeUser(client);
                }
            }
        }
    }
}
