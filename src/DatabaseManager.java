import java.sql.*;
import java.util.*;
import java.io.*;
import java.util.stream.Collectors;

public class DatabaseManager {
    private Properties dbProps;
    private Connection conn;

    public DatabaseManager() {
        dbProps = new Properties();
        try (InputStream input = new FileInputStream("config/dbconfig.properties")) {
            dbProps.load(input);
        } catch (IOException e) {
            Logger.log("Failed to load DB config: " + e.getMessage());
        }
        connect();
    }

    private void connect() {
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(
                dbProps.getProperty("url"),
                dbProps.getProperty("user"),
                dbProps.getProperty("password")
            );
        } catch (Exception e) {
            Logger.log("Database connection error: " + e.getMessage());
            conn = null;
        }
    }

    public void saveAnalysisResult(LogAnalysisResult result) {
        if (conn == null) {
            Logger.log("No database connection. Result not saved.");
            return;
        }
        String sql = "INSERT INTO analysis_results (filename, timestamp, total_lines, error_count, warning_count, info_count, debug_count, top_exceptions) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, result.filename);
            stmt.setTimestamp(2, new java.sql.Timestamp(result.timestamp.getTime()));
            stmt.setInt(3, result.totalLines);
            stmt.setInt(4, result.errorCount);
            stmt.setInt(5, result.warningCount);
            stmt.setInt(6, result.infoCount);
            stmt.setInt(7, result.debugCount);
            String topExceptions = result.exceptionCounts.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .map(e -> e.getKey() + ": " + e.getValue())
                .collect(Collectors.joining(", "));
            stmt.setString(8, topExceptions);
            stmt.executeUpdate();
            Logger.log("Analysis result saved to database.");
        } catch (SQLException e) {
            Logger.log("Failed to save result: " + e.getMessage());
        }
    }
}
