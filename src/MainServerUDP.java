public class MainServerUDP {

    public static void main(String[] args) {
        ServerUDP server = new ServerUDP(5000);
        server.chat();
    }
}
