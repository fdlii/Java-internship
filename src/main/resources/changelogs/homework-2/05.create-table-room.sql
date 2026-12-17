CREATE TABLE IF NOT EXISTS room (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    floor SMALLINT NOT NULL,
    capacity SMALLINT NOT NULL,
    buffer_minutes SMALLINT NOT NULL,
    opens_at TIMESTAMPTZ NOT NULL,
    closes_at TIMESTAMPTZ NOT NULL,
    type VARCHAR(32) NOT NULL,
    hours_seat_cost NUMERIC(7, 2) NOT NULL,
    -- !!! Здесь был вариант сделать таблицу со всем возможным оборудованием,
    -- к примеру проектор, Wi-fi роутер и т. п., но поскольку оборудование жестко привязано к комнате,
    -- решил сделать денормализацию и хранить оборудование в виде строки в базе
    -- и в виде множества в Java-коде.
    equipment VARCHAR(128),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,

    -- Название комнаты и этаж должны быть уникальными для обеспечения целостности
    UNIQUE(name, floor)
);

COMMENT ON TABLE room IS 'Таблица, хранящая все имеющиеся комнаты.';
COMMENT ON COLUMN room.capacity IS 'Вместимость комнаты.';
COMMENT ON COLUMN room.buffer_minutes IS 'Время в минутах, которое требуется, чтобы убрать комнату до следующего собрания (только для комнат с типом FULL).';
COMMENT ON COLUMN room.opens_at IS 'Время открытия комнаты.';
COMMENT ON COLUMN room.closes_at IS 'Время закрытия комнаты.';
COMMENT ON COLUMN room.type IS 'FULL либо PARTIAL, то есть можно забронировать целую переговорку, а можно место(а) в коворкинге.';
COMMENT ON COLUMN room.hours_seat_cost IS 'Цена за 1 место в час';
COMMENT ON COLUMN room.equipment IS 'Оборудование в комнате.';