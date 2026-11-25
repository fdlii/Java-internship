-- Добавление столбца deleted_at ко всем таблицам
ALTER TABLE user_credentials ADD COLUMN deleted_at TIMESTAMPTZ NOT NULL;

-- Проверка значения столбца role
ALTER TABLE user_credentials ADD CONSTRAINT check_role_type
    CHECK (role IN ('ADMIN', 'USER'));
COMMENT ON COLUMN user_credentials.role IS 'Роль пользователя системы.';

-- Добавление индекса к полю логина без учёта регистра
ALTER TABLE user_credentials DROP CONSTRAINT user_credentials_login_key;
CREATE UNIQUE INDEX user_credentials_login_lower_uidx
    ON user_credentials(lower(login));

-- Добавление значения по умолчанию для дат создания и обновления
ALTER TABLE user_credentials
    ALTER COLUMN created_at SET DEFAULT now(),
    ALTER COLUMN updated_at SET DEFAULT now();