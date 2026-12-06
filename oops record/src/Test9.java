

import java.net.*;
import java.io.*;

public class Test9 {
    public static void main(String[] args) {

        System.out.println("Name: A Karthikeyan");
        System.out.println("Register No: 2117250020186");
        System.out.println("----------------------------");

        Thread server = new Thread(() -> {

            try (ServerSocket ss = new ServerSocket(5000)) {

                for (int i = 1; i <= 2; i++) {

                    try (Socket s = ss.accept();
                         BufferedReader in = new BufferedReader(
                             new InputStreamReader(
                                 s.getInputStream()))) {

                        String msg = in.readLine();

                        System.out.println("Server: Client "
                                + i + " Connected");

                        System.out.println("Server: Received: "
                                + msg);
                    }
                }

            } catch (Exception e) {
                System.out.println("Server Error: " + e.getMessage());
            }
        });

        server.start();

        try {
            Thread.sleep(500);

            for (int i = 1; i <= 2; i++) {

                try (Socket s = new Socket("localhost", 5000);
                     PrintWriter out = new PrintWriter(
                         s.getOutputStream(), true)) {

                    out.println("Hello Server from Client " + i);

                    System.out.println("Client " + i
                            + ": Message Sent");
                }

                Thread.sleep(300);
            }

            server.join();

            System.out.println("All Client Sessions Completed!");

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}