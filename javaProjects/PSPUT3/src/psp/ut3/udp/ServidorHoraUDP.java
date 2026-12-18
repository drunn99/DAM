package psp.ut3.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ServidorHoraUDP {

    public static final int PUERTO = 6000;
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {
            System.out.println("Servidor de hora UDP en el puerto " + PUERTO);
            byte[] buffer = new byte[1024];

            while (true) {
                // 1. Preparar un paquete vacío y esperar a que llegue uno
                DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticion);                          // bloquea hasta recibir

                // 2. Leer SOLO los bytes recibidos (getLength), no todo el buffer
                String texto = new String(peticion.getData(), 0, peticion.getLength(),
                        StandardCharsets.UTF_8);
                System.out.println(peticion.getSocketAddress() + " pide: " + texto);

                String respuesta = texto.equalsIgnoreCase("HORA")
                        ? LocalTime.now().format(FORMATO)
                        : texto.equalsIgnoreCase("FECHA")
                        ? LocalDate.now().toString()
                        : "ERROR Petición desconocida";

                // 3. Responder a la dirección y puerto de quien envió la petición
                byte[] datos = respuesta.getBytes(StandardCharsets.UTF_8);
                DatagramPacket envio = new DatagramPacket(datos, datos.length,
                        peticion.getSocketAddress());
                socket.send(envio);
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
