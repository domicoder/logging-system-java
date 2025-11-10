
package loggingsystem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sanchezyander
 * 
 * Logger
 * 
 * @param <T>
 */
public class Logger<T> {
    
    private final List<String> logs;
    private final String filePath;
    private final DateTimeFormatter formatter;

    public Logger(String filePath) {
        this.logs = new ArrayList<>();
        this.filePath = filePath;
        // Formato: 10-11-2025 07:45:30
        this.formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    }
    
    public void logEvent(String event, T objeto) {
        String formatted = formatLog(event, objeto);
        logs.add(formatted);
    }
    
    public void saveLogs() {
        try {
            Path path = Path.of(filePath);

            // crea el archivo si no existe
            if (!Files.exists(path)) {
                Files.createFile(path);
            }

            // escribir todos los logs acumulados
            for (String log : logs) {
                Files.writeString(
                        path,
                        log + System.lineSeparator(),
                        StandardOpenOption.APPEND
                );
            }

            // limpiar la lista en memoria despues de guardar
            logs.clear();

        } catch (IOException e) {
            System.err.println("Error al guardar logs en el archivo: " + e.getMessage());
        }
    }
    
    private String formatLog(String event, T objeto) {
        String timestamp = LocalDateTime.now().format(formatter);
        String objectType = (objeto != null) ? objeto.getClass().getSimpleName() : "null";
        String objectInfo = (objeto != null) ? objeto.toString() : "sin información";

        return String.format("[%s] [%s] [%s] -> %s",
                timestamp,
                event.toUpperCase(),
                objectType,
                objectInfo
        );
    }
}
