CREATE TABLE analysis_results (
    id SERIAL PRIMARY KEY,
    filename VARCHAR(255),
    timestamp TIMESTAMP,
    total_lines INT,
    error_count INT,
    warning_count INT,
    info_count INT,
    debug_count INT,
    top_exceptions TEXT
);
