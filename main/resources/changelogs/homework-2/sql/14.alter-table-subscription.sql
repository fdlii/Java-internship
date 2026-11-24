-- Добавление столбца deleted_at ко всем таблицам
ALTER TABLE subscription ADD COLUMN deleted_at TIMESTAMPTZ NOT NULL;

-- Добавление значения по умолчанию для дат создания и обновления
ALTER TABLE subscription
    ALTER COLUMN created_at SET DEFAULT now(),
    ALTER COLUMN updated_at SET DEFAULT now();

-- Сделал цену в рублях с 2 знаками после запятой
ALTER TABLE subscription ALTER COLUMN cost TYPE NUMERIC(7, 2);
ALTER TABLE subscription ADD CONSTRAINT check_cost_over_zero
    CHECK (cost > 0);

-- Скидка должна быть между 0 и 1
ALTER TABLE subscription ADD CONSTRAINT check_discount_between_zero_and_one
    CHECK (discount >= 0 AND discount <= 1);

-- Добавляем уникальный индекс без учёта регистра
CREATE UNIQUE INDEX subscription_name_lower_uidx
    ON subscription(lower(name));