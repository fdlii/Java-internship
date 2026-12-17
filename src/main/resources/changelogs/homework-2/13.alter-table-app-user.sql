-- Добавление столбца deleted_at ко всем таблицам
ALTER TABLE app_user ADD COLUMN deleted_at TIMESTAMPTZ NOT NULL;

-- Разбиение ФИО на 3 столбца
ALTER TABLE app_user DROP COLUMN name;
ALTER TABLE app_user ADD COLUMN first_name VARCHAR(64) NOT NULL;
ALTER TABLE app_user ADD COLUMN middle_name VARCHAR(64);
ALTER TABLE app_user ADD COLUMN last_name VARCHAR(64) NOT NULL;

-- Добавление значения по умолчанию для дат создания и обновления
ALTER TABLE app_user
    ALTER COLUMN created_at SET DEFAULT now(),
    ALTER COLUMN updated_at SET DEFAULT now();

-- Добавим уникальность к данным пользователя
ALTER TABLE app_user
    ADD CONSTRAINT uq_app_user_credentials UNIQUE(credentials_id);

-- Делаем почту уникальной
ALTER TABLE app_user
    ALTER COLUMN email SET NOT NULL;
CREATE UNIQUE INDEX app_user_email_lower_uidx
    ON app_user(lower(email));