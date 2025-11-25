package utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class DataLogger {

    private static final String LOG_FILE = "temperature_log.txt";

    public static void logToFile(double temperature) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(LocalDateTime.now() + " - Temperature: " + temperature + "\n");
            System.out.println("[FILE] Logged temperature: " + temperature);
        } catch (IOException e) {
            System.out.println("Could not write to log file.");
            e.printStackTrace();
        }
    }
}