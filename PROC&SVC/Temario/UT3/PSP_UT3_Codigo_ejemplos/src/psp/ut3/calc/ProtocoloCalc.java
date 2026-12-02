package psp.ut3.calc;

/**
 * Lógica del protocolo CALC 1.0. No sabe nada de sockets:
 * recibe una línea de texto y devuelve la respuesta.
 * Al no guardar estado, varios hilos pueden usar la misma instancia.
 */
public class ProtocoloCalc {

    public static final String BIENVENIDA = "BIENVENIDO CALC 1.0";

    public String procesar(String linea) {
        if (linea == null || linea.isBlank()) {
            return "ERROR Línea vacía";
        }
        String[] partes = linea.trim().split("\\s+");
        String comando = partes[0].toUpperCase();

        try {
            return switch (comando) {
                case "SUMA" -> {
                    comprobarArgumentos(partes, 2);
                    long a = Long.parseLong(partes[1]);
                    long b = Long.parseLong(partes[2]);
                    yield "OK " + (a + b);
                }
                case "DIVIDE" -> {
                    comprobarArgumentos(partes, 2);
                    long divisor = Long.parseLong(partes[2]);
                    if (divisor == 0) {
                        yield "ERROR No se puede dividir entre 0";
                    }
                    yield "OK " + (Long.parseLong(partes[1]) / divisor);
                }
                case "MEDIA" -> {
                    if (partes.length < 2) {
                        throw new IllegalArgumentException("Falta algún número");
                    }
                    double suma = 0;
                    for (int i = 1; i < partes.length; i++) {
                        suma += Double.parseDouble(partes[i]);
                    }
                    yield "OK " + (suma / (partes.length - 1));
                }
                case "SALIR" -> "OK ADIOS";
                default -> "ERROR Comando desconocido: " + comando;
            };
        } catch (NumberFormatException e) {
            return "ERROR Los argumentos deben ser números";
        } catch (IllegalArgumentException e) {
            return "ERROR " + e.getMessage();
        }
    }

    private void comprobarArgumentos(String[] partes, int esperados) {
        if (partes.length != esperados + 1) {
            throw new IllegalArgumentException(
                    partes[0].toUpperCase() + " necesita " + esperados + " argumentos");
        }
    }
}
