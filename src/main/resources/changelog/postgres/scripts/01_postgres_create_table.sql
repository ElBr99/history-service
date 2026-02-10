-- Таблица request_history

CREATE TABLE IF NOT EXISTS request_history (
    history_id UUID PRIMARY KEY,
    request_id UUID NOT NULL,
    status_code VARCHAR(64) NOT NULL,
    status_name VARCHAR(255) NOT NULL,
    change_source VARCHAR(20) NOT NULL,
    change_service VARCHAR(50) NOT NULL,
    change_datetime TIMESTAMP(0) NOT NULL,
    idempotency_key VARCHAR(50) UNIQUE NOT NULL
);