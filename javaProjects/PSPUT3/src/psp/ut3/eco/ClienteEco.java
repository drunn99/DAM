package psp.ut3.eco;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ClienteEco {

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";

        // 1. Conectarse al servidor (si no hay nadie escuchando: ConnectException)
        try (Socket socket = new Socket(host, ServidorEco.PUERTO);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(),
                             StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(
                     socket.getOutputStream(), true, StandardCharsets.UTF_8)) {

            String[] mensajes = {"Hola", "¿Me oyes?", "Adiós"};
            for (String m : mensajes) {
                salida.println(m);                       // 2. Enviar una línea
                String respuesta = entrada.readLine();   // 3. Esperar la respuesta
                System.out.println("Servidor: " + respuesta);
            }
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
        // 4. Al salir del try se cierra el socket: el servidor recibe null
    }
}
