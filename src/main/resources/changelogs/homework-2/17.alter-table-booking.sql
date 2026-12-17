-- Добавление столбца deleted_at ко всем таблицам
ALTER TABLE booking ADD COLUMN deleted_at TIMESTAMPTZ NOT NULL;

-- Добавление значения по умолчанию для дат создания и обновления
ALTER TABLE booking
    ALTER COLUMN created_at SET DEFAULT now(),
    ALTER COLUMN updated_at SET DEFAULT now();

-- Проверка значения столбца status
ALTER TABLE booking ADD CONSTRAINT check_status_type
    CHECK (status IN ('ACTIVE', 'EXPIRED', 'CANCELLED', 'PENDING'));
COMMENT ON COLUMN booking.status IS 'Статус бронирования.';

-- Проверка, что забронировано больше 0 мест
ALTER TABLE booking ADD CONSTRAINT check_capacity_over_zero
    CHECK (capacity > 0);

-- Стоимость должна быть больше 0
ALTER TABLE booking ADD CONSTRAINT check_final_cost_over_zero
    CHECK (final_cost > 0);

-- Конец бронирования позже начала
ALTER TABLE booking ADD CONSTRAINT check_start_less_than_end CHECK (start_at < end_at);