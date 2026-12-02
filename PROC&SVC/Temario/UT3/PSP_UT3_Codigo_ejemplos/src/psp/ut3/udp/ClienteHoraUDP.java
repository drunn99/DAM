package psp.ut3.udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;

public class ClienteHoraUDP {

    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        InetAddress servidor = InetAddress.getByName(host);

        // Sin puerto: el sistema operativo elige uno libre
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(2000);               // no esperar para siempre

            byte[] datos = "HORA".getBytes(StandardCharsets.UTF_8);
            DatagramPacket peticion = new DatagramPacket(datos, datos.length,
                    servidor, ServidorHoraUDP.PUERTO);

            byte[] buffer = new byte[1024];
            DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);

            // UDP no reenvía lo que se pierde: lo hacemos nosotros, hasta 3 intentos
            for (int intento = 1; intento <= 3; intento++) {
                socket.send(peticion);
                try {
                    socket.receive(respuesta);
                    String hora = new String(respuesta.getData(), 0,
                            respuesta.getLength(),
                            StandardCharsets.UTF_8);
                    System.out.println("Hora del servidor: " + hora);
                    return;
                } catch (SocketTimeoutException e) {
                    System.out.println("Intento " + intento + ": sin respuesta");
                }
            }
            System.out.println("El servidor no responde");
        }
    }
}
