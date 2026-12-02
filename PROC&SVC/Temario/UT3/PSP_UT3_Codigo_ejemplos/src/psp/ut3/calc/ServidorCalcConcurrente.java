package psp.ut3.calc;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Servidor CALC concurrente: un hilo virtual por cliente. */
public class ServidorCalcConcurrente {

    public static void main(String[] args) {
        ProtocoloCalc protocolo = new ProtocoloCalc();   // sin estado: se comparte

        try (ServerSocket servidor = new ServerSocket(ServidorCalc.PUERTO);
             ExecutorService hilos = Executors.newVirtualThreadPerTaskExecutor()) {

            System.out.println("Servidor CALC (concurrente) en el puerto "
                    + ServidorCalc.PUERTO);
            while (true) {
                Socket cliente = servidor.accept();         // main solo acepta
                hilos.submit(new AtencionCliente(cliente, protocolo)); // otro atiende
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}
