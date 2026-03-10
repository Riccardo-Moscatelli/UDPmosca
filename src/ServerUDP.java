import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ServerUDP {

    private int porta;
    private DatagramSocket socket;

    public ServerUDP(int porta) {
        this.porta = porta;
        try {
            socket = new DatagramSocket(porta);
            System.out.println("Server UDP in ascolto sulla porta " + porta);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void chat() {
        Scanner scanner = new Scanner(System.in);
        byte[] buffer = new byte[1024];

        try {
            while (true) {
                DatagramPacket pacchetto = new DatagramPacket(buffer, buffer.length);
                socket.receive(pacchetto);

                String messaggio = new String(pacchetto.getData(), 0, pacchetto.getLength());
                InetAddress clientAddr = pacchetto.getAddress();
                int clientPort = pacchetto.getPort();

                if (messaggio.equalsIgnoreCase("esci")) {
                    System.out.println("Il client ha chiuso la comunicazione");
                    break;
                }


                System.out.println("CLIENT: " + messaggio);

                System.out.print("SERVER scrivi: ");
                String risposta = scanner.nextLine();

                byte[] rispostaBuffer = risposta.getBytes();
                DatagramPacket pacchettoRisposta = new DatagramPacket(rispostaBuffer, rispostaBuffer.length, clientAddr, clientPort);
                socket.send(pacchettoRisposta);

                if (risposta.equalsIgnoreCase("esci")) break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            socket.close();
        }
    }
}
