CREATE TABLE IF NOT EXISTS archive_documents (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    doc_code VARCHAR(32) NOT NULL UNIQUE,
    title VARCHAR(200) NOT NULL,
    clearance_level INT NOT NULL DEFAULT 1,
    body_text TEXT NOT NULL,
    redacted_body_text TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);