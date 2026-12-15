package psp.ut3.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteChat {

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "10.16.159.21";

        try (Socket socket = new Socket(host, ServidorChat.PUERTO)) {
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(),
                            StandardCharsets.UTF_8));
            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);

            // Hilo receptor: muestra lo que llega, aunque el usuario no escriba
            Thread receptor = Thread.ofPlatform().daemon().start(() -> {
                try {
                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        System.out.println(linea);
                    }
                } catch (IOException e) {
                    // el socket se ha cerrado: terminamos
                }
                System.out.println("Conexión cerrada por el servidor");
            });

            // Hilo main: lee del teclado y envía
            Scanner teclado = new Scanner(System.in);
            while (teclado.hasNextLine()) {
                String texto = teclado.nextLine();
                if (texto.equalsIgnoreCase("/salir")) {
                    break;
                }
                salida.println(texto);
            }
        }   // al cerrar el socket, el receptor recibe null o una excepción y termina
    }
}
