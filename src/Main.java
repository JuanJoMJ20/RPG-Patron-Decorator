import server.GameServer;

public class Main {
    public static void main(String[] args) {
        System.out.println("Cargando módulos del juego...");
        GameServer server = new GameServer();
        server.startServer();
    }
}