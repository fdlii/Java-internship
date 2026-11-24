-- Добавление столбца deleted_at ко всем таблицам
ALTER TABLE user_subscription ADD COLUMN deleted_at TIMESTAMPTZ NOT NULL;

-- Добавление значения по умолчанию для дат создания и обновления
ALTER TABLE user_subscription
    ALTER COLUMN created_at SET DEFAULT now(),
    ALTER COLUMN updated_at SET DEFAULT now();

-- Сделал окончательную цену в рублях с 2 знаками после запятой
ALTER TABLE user_subscription ALTER COLUMN final_cost TYPE NUMERIC(7, 2);
ALTER TABLE user_subscription ADD CONSTRAINT check_cost_over_zero
    CHECK (final_cost > 0);

-- Добавил дату начала подписки
ALTER TABLE user_subscription DROP COLUMN number_of_month;
ALTER TABLE user_subscription ADD COLUMN starts_at TIMESTAMPTZ NOT NULL;
ALTER TABLE user_subscription ADD CONSTRAINT check_starts_less_than_expires CHECK (starts_at < expires_at);