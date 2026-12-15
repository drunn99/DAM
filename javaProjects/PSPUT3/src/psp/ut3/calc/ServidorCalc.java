package psp.ut3.calc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;

/** Servidor CALC secuencial: atiende a un cliente detrás de otro. */
public class ServidorCalc {

    public static final int PUERTO = 5001;
    private static final int TIEMPO_INACTIVIDAD_MS = 60_000;

    public static void main(String[] args) {
        ProtocoloCalc protocolo = new ProtocoloCalc();

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor CALC (secuencial) en el puerto " + PUERTO);
            while (true) {
                try (Socket cliente = servidor.accept()) {
                    atender(cliente, protocolo);
                } catch (IOException e) {
                    System.err.println("Error con un cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo abrir el puerto: " + e.getMessage());
        }
    }

    static void atender(Socket cliente, ProtocoloCalc protocolo) throws IOException {
        String quien = cliente.getRemoteSocketAddress().toString();
        System.out.println("[" + quien + "] conectado");

        // Si el cliente no envía nada en 60 s, readLine() lanza SocketTimeoutException
        cliente.setSoTimeout(TIEMPO_INACTIVIDAD_MS);

        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(cliente.getInputStream(),
                        StandardCharsets.UTF_8));
        PrintWriter salida = new PrintWriter(
                cliente.getOutputStream(), true, StandardCharsets.UTF_8);

        salida.println(ProtocoloCalc.BIENVENIDA);
        try {
            String linea;
            while ((linea = entrada.readLine()) != null) {
                String respuesta = protocolo.procesar(linea);
                System.out.println("[" + quien + "] " + linea + " -> " + respuesta);
                salida.println(respuesta);
                if (respuesta.equals("OK ADIOS")) {
                    break;               // fin de la conversación pactado
                }
            }
        } catch (SocketTimeoutException e) {
            salida.println("ERROR Tiempo de inactividad agotado");
        }
        System.out.println("[" + quien + "] desconectado");
    }
}
