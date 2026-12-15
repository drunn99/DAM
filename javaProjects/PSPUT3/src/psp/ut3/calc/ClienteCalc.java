package psp.ut3.calc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteCalc {

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : ServidorCalc.PUERTO;

        try (Socket socket = new Socket()) {
            // Conexión con tiempo máximo de 3 s (si no, podría esperar mucho más)
            socket.connect(new InetSocketAddress(host, puerto), 3000);

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(),
                            StandardCharsets.UTF_8));
            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);
            Scanner teclado = new Scanner(System.in);

            System.out.println(entrada.readLine());          // mensaje de bienvenida
            String respuesta = "";
            while (!respuesta.equals("OK ADIOS")) {
                System.out.print("> ");
                if (!teclado.hasNextLine()) {
                    break;
                }
                salida.println(teclado.nextLine());
                respuesta = entrada.readLine();
                if (respuesta == null) {         // el servidor cerró la conexión
                    System.out.println("El servidor ha cerrado la conexión");
                    break;
                }
                System.out.println(respuesta);
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
