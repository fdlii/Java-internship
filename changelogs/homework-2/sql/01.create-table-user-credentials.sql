CREATE TABLE IF NOT EXISTS user_credentials (
    id BIGSERIAL PRIMARY KEY,
    login VARCHAR(100) NOT NULL UNIQUE,
    password_hashed VARCHAR(255) NOT NULL,
    role VARCHAR(16) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

COMMENT ON TABLE user_credentials IS 'Таблица для хранения регестрационных данных всех пользователей.';
COMMENT ON COLUMN user_credentials.role IS 'Ролью может быть ADMIN или обычный USER.';