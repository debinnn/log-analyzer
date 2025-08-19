import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private static final String LOG_FILE = "logs/tool.log";

    public static void log(String message) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String logMsg = timestamp + " - " + message;
        System.out.println("[LOG] " + logMsg);
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(logMsg + "\n");
        } catch (IOException e) {
            System.out.println("[LOG] Failed to write to log file: " + e.getMessage());
        }
    }
}
