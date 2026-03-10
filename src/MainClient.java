public class MainClient {

    public static void main(String[] args) {

        ClientUDP client = new ClientUDP("Riccardo");
        client.connetti("localhost", 5000);
        client.chat();
    }
}
