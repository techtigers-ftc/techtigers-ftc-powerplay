package team.techtigers.ftc.core;

import org.junit.jupiter.api.Test;

import team.techtigers.ftc.core.debug.Client;
import team.techtigers.ftc.core.debug.ClientList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ClientListTest {

    @Test
    public void testAppend() {
        Client client = new Client();
        ClientList clientList = new ClientList();

        clientList.addUser(client);

        assertEquals(1, clientList.userCount());
    }

    @Test
    public void testRemove() {
        Client client = new Client();
        ClientList clientList = new ClientList();

        clientList.addUser(client);
        clientList.removeUser(client);

        assertEquals(0, clientList.userCount());
    }

    @Test
    public void testAppend10() {
        Client client = new Client();
        ClientList clientList = new ClientList();

        for (int i = 0; i < 10; i++) {
            clientList.addUser(client);
        }
        assertEquals(10, clientList.userCount());
    }
}
