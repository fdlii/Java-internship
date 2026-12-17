CREATE TABLE IF NOT EXISTS app_user (
    id BIGSERIAL PRIMARY KEY,
    credentials_id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255),
    phone VARCHAR(64) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT fk_credentials
        FOREIGN KEY (credentials_id)
        REFERENCES user_credentials(id)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);

COMMENT ON TABLE app_user IS 'Таблица для хранения клиентов.';