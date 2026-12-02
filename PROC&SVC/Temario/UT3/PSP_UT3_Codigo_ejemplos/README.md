# PSP · UT3 · Código de los ejemplos de los apuntes

Java 21 o superior. Desde esta carpeta:

    javac -d out src/psp/ut3/*/*.java

Arranca siempre primero el servidor (una terminal) y después el cliente (otra terminal).

| Ejemplo | Servidor | Cliente | Puerto |
|---|---|---|---|
| InetAddress | `java -cp out psp.ut3.red.InfoRed` | — | — |
| Eco (6.4) | `java -cp out psp.ut3.eco.ServidorEco` | `java -cp out psp.ut3.eco.ClienteEco [ip]` | 5000 |
| CALC secuencial (7.4) | `java -cp out psp.ut3.calc.ServidorCalc` | `java -cp out psp.ut3.calc.ClienteCalc [ip] [puerto]` | 5001 |
| CALC concurrente (8.4) | `java -cp out psp.ut3.calc.ServidorCalcConcurrente` | igual que el anterior | 5001 |
| Chat (8.5) | `java -cp out psp.ut3.chat.ServidorChat` | `java -cp out psp.ut3.chat.ClienteChat [ip]` | 5002 |
| Hora UDP (9.2) | `java -cp out psp.ut3.udp.ServidorHoraUDP` | `java -cp out psp.ut3.udp.ClienteHoraUDP [ip]` | 6000 (UDP) |
