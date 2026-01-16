package server;

import java.io.*;
import java.net.Socket;

public class ClientHandler extends Thread {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // LOGIN
            out.println("USERNAME:");
            String username = in.readLine();

            out.println("PASSWORD:");
            String password = in.readLine();

            if (!UserDatabase.checkLogin(username, password)) {
                out.println("LOGIN FALLITO");
                socket.close();
                return;
            }

            out.println("LOGIN OK");

            FootballAnalyzer analyzer = new FootballAnalyzer();

            while (true) {
                out.println("MENU:");
                out.println("1 - Probabilità di vittoria");
                out.println("2 - Esci");

                String choice = in.readLine();

                if (choice.equals("1")) {
                    out.println("Goal fatti:");
                    int goalFatti = Integer.parseInt(in.readLine());

                    out.println("Goal subiti:");
                    int goalSubiti = Integer.parseInt(in.readLine());

                    out.println("Possesso palla (%):");
                    int possesso = Integer.parseInt(in.readLine());

                    out.println("Tiri in porta:");
                    int tiri = Integer.parseInt(in.readLine());

                    String result = analyzer.calcolaProbabilita(
                            goalFatti, goalSubiti, possesso, tiri);

                    out.println(result);
                } else if (choice.equals("2")) {
                    out.println("DISCONNESSIONE");
                    break;
                }
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

