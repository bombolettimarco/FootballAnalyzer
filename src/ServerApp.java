package server;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerApp {

    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server avviato sulla porta " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connesso");
                new ClientHandler(clientSocket).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
