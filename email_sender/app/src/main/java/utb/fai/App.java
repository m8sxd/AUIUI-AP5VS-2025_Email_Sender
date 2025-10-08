package utb.fai;

public class App {
    public static void main(String[] args) {
        if (args.length < 6) {
            System.err.println("Použití: java -jar app.jar <host> <port> <odesilatel> <prijemce> <predmet> <zprava>");
            System.err.println("Např.: java -jar app.jar localhost 9999 sender@email.com recipient@email.com Subject1 'Text Message'");
            System.exit(1);
        }

        String host = args[0];
        int port = 0;
        try {
            port = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.err.println("Chyba: Port musí být platné číslo.");
            System.exit(1);
        }

        String sender = args[2];
        String recipient = args[3];
        String subject = args[4];
        String body = args[5];

        try {
            EmailSender.sendEmail(host, port, sender, recipient, subject, body);
            System.out.println("E-mail úspěšně odeslán na " + recipient + " přes " + host + ":" + port);
        } catch (Exception e) {
            System.err.println("Chyba při odesílání e-mailu: " + e.getMessage());
            System.exit(1);
        }
    }
}