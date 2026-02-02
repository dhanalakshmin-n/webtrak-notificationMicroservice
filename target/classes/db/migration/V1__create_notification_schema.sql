-- Notification schema: email send log, failure log (retry once, log failures)
CREATE SCHEMA IF NOT EXISTS notification_schema;

CREATE TABLE notification_schema.email_log (
    id              BIGSERIAL PRIMARY KEY,
    recipient       VARCHAR(255) NOT NULL,
    subject         VARCHAR(500),
    status          VARCHAR(50) NOT NULL,
    sent_at         TIMESTAMP,
    failure_reason  TEXT,
    retry_count     INT NOT NULL DEFAULT 0,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_email_log_status ON notification_schema.email_log(status);
CREATE INDEX idx_email_log_recipient ON notification_schema.email_log(recipient);
