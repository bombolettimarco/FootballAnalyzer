package client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientApp {

    public static void main(String[] args) {

        String serverAddress = "localhost";
        int port = 5000;

        try (
                Socket socket = new Socket(serverAddress, port);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {
            // LOGIN
            System.out.println(in.readLine());
            out.println(scanner.nextLine());

            System.out.println(in.readLine());
            out.println(scanner.nextLine());

            String response = in.readLine();
            System.out.println(response);

            if (!response.equals("LOGIN OK"))
                return;

            while (true) {
                System.out.println(in.readLine());
                System.out.println(in.readLine());
                System.out.println(in.readLine());

                String choice = scanner.nextLine();
                out.println(choice);

                if (choice.equals("1")) {
                    System.out.println(in.readLine());
                    out.println(scanner.nextLine());

                    System.out.println(in.readLine());
                    out.println(scanner.nextLine());

                    System.out.println(in.readLine());
                    out.println(scanner.nextLine());

                    System.out.println(in.readLine());
                    out.println(scanner.nextLine());

                    System.out.println(in.readLine());
                } else if (choice.equals("2")) {
                    System.out.println(in.readLine());
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
