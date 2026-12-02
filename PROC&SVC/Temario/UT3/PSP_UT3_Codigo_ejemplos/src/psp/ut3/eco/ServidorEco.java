package psp.ut3.eco;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServidorEco {

    public static final int PUERTO = 5000;

    public static void main(String[] args) {
        // 1. Reservar el puerto y ponerse a escuchar
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor de eco escuchando en el puerto " + PUERTO);

            while (true) {
                // 2. Esperar a un cliente (el hilo se bloquea aquí)
                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(
                             new InputStreamReader(cliente.getInputStream(),
                                     StandardCharsets.UTF_8));
                     PrintWriter salida = new PrintWriter(
                             cliente.getOutputStream(), true, StandardCharsets.UTF_8)) {

                    System.out.println("Conectado: "
                            + cliente.getRemoteSocketAddress());

                    // 3. Leer hasta que el cliente cierre (readLine devuelve null)
                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        System.out.println("Recibido: " + linea);
                        salida.println("ECO: " + linea);      // 4. Responder
                    }
                    System.out.println("El cliente ha cerrado la conexión");

                } catch (IOException e) {
                    // Un fallo con un cliente no debe tumbar el servidor
                    System.err.println("Error con el cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo abrir el puerto " + PUERTO + ": "
                    + e.getMessage());
        }
    }
}
