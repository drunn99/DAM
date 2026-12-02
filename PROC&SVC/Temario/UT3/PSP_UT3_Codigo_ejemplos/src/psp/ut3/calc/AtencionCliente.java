package psp.ut3.calc;

import java.io.IOException;
import java.net.Socket;

/** Tarea que atiende a UN cliente. Cada cliente tendrá su propia instancia. */
public class AtencionCliente implements Runnable {

    private final Socket cliente;
    private final ProtocoloCalc protocolo;

    public AtencionCliente(Socket cliente, ProtocoloCalc protocolo) {
        this.cliente = cliente;
        this.protocolo = protocolo;
    }

    @Override
    public void run() {
        try (cliente) {                          // se cierra al terminar la tarea
            ServidorCalc.atender(cliente, protocolo);
        } catch (IOException e) {
            System.err.println("Error con " + cliente.getRemoteSocketAddress()
                    + ": " + e.getMessage());
        }
    }
}
