import java.io.*;
import java.util.*;
import java.util.regex.*;

class LogAnalysisResult {
    String filename;
    int totalLines;
    int errorCount;
    int warningCount;
    int infoCount;
    int debugCount;
    Map<String, Integer> exceptionCounts;
    Date timestamp;

    LogAnalysisResult(String filename) {
        this.filename = filename;
        this.exceptionCounts = new HashMap<>();
        this.timestamp = new Date();
    }

    void printReport() {
        System.out.println("=== Log Analysis Report ===");
        System.out.println("File: " + filename);
        System.out.println("Total Lines Processed: " + totalLines);
        System.out.println("Errors Found: " + errorCount);
        System.out.println("Warnings Found: " + warningCount);
        System.out.println("Info Found: " + infoCount);
        System.out.println("Debug Found: " + debugCount);
        System.out.println("Most Common Issues:");
        exceptionCounts.entrySet().stream()
            .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
            .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue() + " occurrences"));
    }
}

public class LogAnalyzer {
    private static final String[] LOG_LEVELS = {"ERROR", "WARN", "INFO", "DEBUG"};
    private static final String[] EXCEPTIONS = {
        "NullPointerException", "SQLException", "IOException", "FileNotFoundException", "ArrayIndexOutOfBoundsException", "ClassNotFoundException", "IllegalArgumentException", "NumberFormatException", "Connection timeout"
    };

    public LogAnalysisResult analyze(String filePath) {
        LogAnalysisResult result = new LogAnalysisResult(filePath);
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                result.totalLines++;
                for (String level : LOG_LEVELS) {
                    if (line.contains(level)) {
                        switch (level) {
                            case "ERROR": result.errorCount++; break;
                            case "WARN": result.warningCount++; break;
                            case "INFO": result.infoCount++; break;
                            case "DEBUG": result.debugCount++; break;
                        }
                    }
                }
                for (String exc : EXCEPTIONS) {
                    Pattern p = Pattern.compile("\\b" + exc + "\\b");
                    Matcher m = p.matcher(line);
                    if (m.find()) {
                        result.exceptionCounts.put(exc, result.exceptionCounts.getOrDefault(exc, 0) + 1);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Log file not found: " + filePath);
            Logger.log("FileNotFoundException: " + e.getMessage());
            return null;
        } catch (IOException e) {
            System.out.println("Error reading log file: " + filePath);
            Logger.log("IOException: " + e.getMessage());
            return null;
        }
        return result;
    }
}
