# Java Automated Log Analyzer Utility

## Overview
This project is a command-line Java application that analyzes log files, generates summary reports, and stores results in a PostgreSQL database for historical tracking.

## Features
- Efficient line-by-line log file processing
- Counts log event types: ERROR, WARN, INFO, DEBUG
- Detects common Java exceptions (NullPointerException, SQLException, IOException, etc.)
- Generates formatted console reports
- Stores analysis results in PostgreSQL
- Handles missing files and database errors gracefully
- Extensible for different log formats
- Basic logging for the tool itself
- Configuration file support for database connection

## Project Structure
- `src/` - Java source files
  - `Main.java` - Entry point, command-line argument handling
  - `LogAnalyzer.java` - Core log processing logic
  - `DatabaseManager.java` - PostgreSQL operations
  - `Logger.java` - Basic logging utility
- `config/` - Configuration files
  - `dbconfig.properties` - Database connection details
- `logs/` - Sample log files for testing
- `sql/` - SQL scripts for database setup
- `.github/copilot-instructions.md` - Copilot instructions
- `README.md` - Setup and usage instructions

## Setup Instructions
1. Ensure Java (JDK 8+) is installed
2. Ensure PostgreSQL is installed and running
3. Create the database and table using the provided SQL script
4. Update `config/dbconfig.properties` with your database details
5. Compile the project:
   ```
   javac -d bin src/*.java
   ```
6. Run the analyzer:
   ```
   java -cp bin Main logs/sample.log
   ```

## Database Setup
See `sql/create_analysis_results_table.sql` for table creation.

## Sample Output
```
=== Log Analysis Report ===
File: logs/sample.log
Total Lines Processed: 15,420
Errors Found: 23
Warnings Found: 8
Most Common Issues:

java.lang.NullPointerException: 12 occurrences
java.sql.SQLException: 6 occurrences
Connection timeout: 5 occurrences
```

## Extensibility
- Add new log formats by extending `LogAnalyzer`
- Add new exception types in the pattern list

## License
MIT
