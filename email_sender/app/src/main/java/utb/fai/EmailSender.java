package utb.fai;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class EmailSender {

    public static void sendEmail(String host, int port, String sender, String recipient, String subject, String body) throws Exception {
        try (Socket socket = new Socket(host, port);
             PrintWriter serverOutput = new PrintWriter(socket.getOutputStream(), true);
             Scanner serverInput = new Scanner(socket.getInputStream())) {

            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
            }

            serverOutput.println("EHLO " + host);
            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
                while (serverInput.hasNextLine() && !response.startsWith("250")) {
                    response = serverInput.nextLine();
                    System.out.println("<- " + response);
                }
            }

            serverOutput.println("MAIL FROM: <" + sender + ">");
            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
            }

            serverOutput.println("RCPT TO: <" + recipient + ">");
            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
            }

            serverOutput.println("DATA");
            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
            }

            serverOutput.println("Subject: " + subject);
            serverOutput.println();
            serverOutput.println(body);
            serverOutput.println(".");
            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
            }

            serverOutput.println("QUIT");

            if (serverInput.hasNextLine()) {
                String response = serverInput.nextLine();
                System.out.println("<- " + response);
                if (response.startsWith("221")) {
                    System.out.println("Spojení uzavřeno. Server potvrdil rozloučení.");
                } else {
                    System.out.println("Upozornění: Očekávaná odpověď 221 nebyla přijata.");
                }
            } else {
                System.out.println("Upozornění: Server neposlal odpověď na QUIT před uzavřením.");
            }
        }
    }
}