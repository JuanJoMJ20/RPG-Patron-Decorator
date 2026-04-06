package server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

import decorators.FireSword;
import decorators.SteelArmor;
import decorators.StrengthBuff;
import logic.CombatSimulator;
import logic.Enemy;
import model.BasicHero;
import model.Hero;

public class GameServer {

    public void startServer() {
        try {
            // Inicia el servidor en el puerto 8080
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            
            // Ruta para cargar la página web (Frontend)
            server.createContext("/", new FrontendHandler());
            
            // Ruta API para recibir el equipamiento y simular la pelea
            server.createContext("/api/combat", new CombatApiHandler());

            server.setExecutor(null);
            server.start();
            System.out.println("Servidor web iniciado con éxito. Abre http://localhost:8080 en tu navegador.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Manejador para devolver el HTML, CSS y JS al navegador
    static class FrontendHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) {
                path = "/index.html";
            }
            
            File file = new File("frontend" + path);
            if (file.exists()) {
                byte[] bytes = Files.readAllBytes(file.toPath());
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            } else {
                String errorMsg = "Archivo no encontrado en la carpeta frontend.";
                exchange.sendResponseHeaders(404, errorMsg.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(errorMsg.getBytes());
                os.close();
            }
        }
    }

    // Manejador que aplica el Patrón Decorator
    static class CombatApiHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Leer los parámetros enviados desde la web (?armor=true&sword=true...)
            String query = exchange.getRequestURI().getQuery();
            Map<String, String> params = parseQueryParameters(query);

            // 1. Instanciar el Componente Base
            Hero myHero = new BasicHero();

            // 2. Aplicar Decoradores dinámicamente según la elección del jugador
            if ("true".equals(params.get("armor"))) {
                myHero = new SteelArmor(myHero);
            }
            if ("true".equals(params.get("sword"))) {
                myHero = new FireSword(myHero);
            }
            if ("true".equals(params.get("buff"))) {
                myHero = new StrengthBuff(myHero);
            }

            // 3. Crear un Enemigo de prueba
            Enemy orc = new Enemy("Orco Furioso", 150, 30, 15);

            // 4. Iniciar simulación y obtener el reporte
            String battleLog = CombatSimulator.fight(myHero, orc);

            // 5. Devolver el texto al navegador
            byte[] response = battleLog.getBytes("UTF-8");
            exchange.getResponseHeaders().add("Content-Type", "text/plain; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);
            
            OutputStream os = exchange.getResponseBody();
            os.write(response);
            os.close();
        }

        private Map<String, String> parseQueryParameters(String query) {
            Map<String, String> result = new HashMap<>();
            if (query != null) {
                for (String param : query.split("&")) {
                    String[] entry = param.split("=");
                    if (entry.length > 1) {
                        result.put(entry[0], entry[1]);
                    }
                }
            }
            return result;
        }
    }
}