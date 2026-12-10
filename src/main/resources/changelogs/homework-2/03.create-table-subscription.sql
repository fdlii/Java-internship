CREATE TABLE IF NOT EXISTS subscription (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(32) NOT NULL,
    cost INTEGER NOT NULL,
    discount NUMERIC(3, 2) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

COMMENT ON TABLE subscription IS 'Таблица для хранения всех видов абонементов.';
COMMENT ON COLUMN subscription.name IS 'Название абонемента.';
COMMENT ON COLUMN subscription.cost IS 'Цена абонемента.';
COMMENT ON COLUMN subscription.discount IS 'Скидка на общую стоимость бронирования.';