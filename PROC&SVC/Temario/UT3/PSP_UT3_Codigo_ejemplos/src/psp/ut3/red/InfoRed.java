package psp.ut3.red;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InfoRed {

    public static void main(String[] args) {
        try {
            // 1. El propio equipo
            InetAddress local = InetAddress.getLocalHost();
            System.out.println("Mi equipo: " + local.getHostName()
                    + " -> " + local.getHostAddress());

            // 2. La dirección de loopback (siempre es este mismo equipo)
            InetAddress loopback = InetAddress.getLoopbackAddress();
            System.out.println("Loopback:  " + loopback.getHostName()
                    + " -> " + loopback.getHostAddress());

            // 3. Resolver un nombre de dominio (pregunta al servidor DNS)
            InetAddress[] direcciones = InetAddress.getAllByName("www.educa.jcyl.es");
            for (InetAddress d : direcciones) {
                System.out.println("educa.jcyl.es -> " + d.getHostAddress());
            }

            // 4. A partir de una IP escrita como texto (no consulta el DNS)
            InetAddress ip = InetAddress.getByName("192.168.1.10");
            System.out.println("IP escrita a mano: " + ip.getHostAddress());

        } catch (UnknownHostException e) {
            // El nombre no existe o no hay conexión con el servidor DNS
            System.err.println("No se pudo resolver el nombre: " + e.getMessage());
        }
    }
}
