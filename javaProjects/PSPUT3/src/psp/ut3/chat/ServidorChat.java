package psp.ut3.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/** Chat: lo que escribe un cliente se reenvía a todos los demás. */
public class ServidorChat {

    public static final int PUERTO = 5002;

    // Datos compartidos por todos los hilos: deben ser seguros para concurrencia
    private static final Set<PrintWriter> salidas = ConcurrentHashMap.newKeySet();
    private static final AtomicInteger contador = new AtomicInteger();

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO);
             ExecutorService hilos = Executors.newVirtualThreadPerTaskExecutor()) {
            System.out.println("Chat escuchando en el puerto " + PUERTO);
            while (true) {
                Socket cliente = servidor.accept();
                hilos.submit(() -> atender(cliente));
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }

    private static void atender(Socket cliente) {
        String nombre = "usuario" + contador.incrementAndGet();
        PrintWriter salida = null;
        try (cliente;
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(cliente.getInputStream(),
                             StandardCharsets.UTF_8))) {

            salida = new PrintWriter(

                    cliente.getOutputStream(), true, StandardCharsets.UTF_8);
            salida.println("Bienvenido, eres " + nombre);
            difundir("*** " + nombre + " se ha unido al chat");
            salidas.add(salida);

            String linea;
            while ((linea = entrada.readLine()) != null) {
                difundir(nombre + ": " + linea);
            }
        } catch (IOException e) {
            System.err.println(nombre + ": " + e.getMessage());
        } finally {
            if (salida != null) {
                salidas.remove(salida);      // pase lo que pase, deja de recibir
            }
            difundir("*** " + nombre + " ha salido del chat");
        }
    }

    private static void difundir(String mensaje) {
        System.out.println(mensaje);
        for (PrintWriter s : salidas) {
            synchronized (s) {           // un solo hilo escribe a la vez en él
                s.println(mensaje);
            }
        }
    }
}
