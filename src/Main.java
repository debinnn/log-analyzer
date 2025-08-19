import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Main <log_file_path>");
            Logger.log("No log file path provided.");
            return;
        }
        String logFilePath = args[0];
        Logger.log("Starting analysis for: " + logFilePath);
        LogAnalyzer analyzer = new LogAnalyzer();
        LogAnalysisResult result = analyzer.analyze(logFilePath);
        if (result != null) {
            result.printReport();
            DatabaseManager dbManager = new DatabaseManager();
            dbManager.saveAnalysisResult(result);
        } else {
            Logger.log("Analysis failed or file not found.");
        }
    }
}
