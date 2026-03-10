import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClientUDP {

    private String nome;
    private int portaServer;
    private InetAddress indirizzoServer;
    private DatagramSocket socket;

    public ClientUDP(String nome) {
        this.nome = nome;
    }

    public void connetti(String hostServer, int portaServer) {
        try {
            this.indirizzoServer = InetAddress.getByName(hostServer);
            this.portaServer = portaServer;
            socket = new DatagramSocket();
            System.out.println("Client " + nome + " pronto a inviare messaggi al server UDP");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void chat() {
        Scanner scanner = new Scanner(System.in);
        String messaggio;

        try {
            while (true) {

                System.out.print("CLIENT scrivi: ");
                messaggio = scanner.nextLine();

                byte[] buffer = messaggio.getBytes();
                DatagramPacket pacchetto = new DatagramPacket(buffer, buffer.length, indirizzoServer, portaServer);
                socket.send(pacchetto);

                if (messaggio.equalsIgnoreCase("esci")) break;


                byte[] riceviBuffer = new byte[1024];
                DatagramPacket pacchettoRicevuto = new DatagramPacket(riceviBuffer, riceviBuffer.length);
                socket.receive(pacchettoRicevuto);

                String risposta = new String(pacchettoRicevuto.getData(), 0, pacchettoRicevuto.getLength());
                System.out.println("SERVER: " + risposta);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            socket.close();
        }
    }
}