-- Добавление столбца deleted_at ко всем таблицам
ALTER TABLE room ADD COLUMN deleted_at TIMESTAMPTZ NOT NULL;

-- Уникальный номер комнаты для замены ограничения
ALTER TABLE room ADD COLUMN code VARCHAR;
ALTER TABLE room DROP CONSTRAINT room_name_floor_key;

-- Проверка значения room.type и удаление комментария
ALTER TABLE room ADD CONSTRAINT check_type_and_buffer_minutes
    CHECK (
        (type = 'FULL' AND buffer_minutes > 0)
        OR (type = 'PARTIAL' AND buffer_minutes = 0)
    );
COMMENT ON COLUMN room.type IS 'Тип комнаты, можно забронировать целую переговорку, а можно место(а) в коворкинге.';

-- Время открытия комнаты теперь действительно время, а не дата
ALTER TABLE room ALTER COLUMN opens_at TYPE TIME;
ALTER TABLE room ALTER COLUMN closes_at TYPE TIME;

-- Оборудование - массив строк
ALTER TABLE room ALTER COLUMN equipment TYPE text[]
    USING string_to_array(equipment, ',');

-- Вместимость комнаты должна быть больше 0
ALTER TABLE room ADD CONSTRAINT check_capacity_count
    CHECK (capacity > 0);

-- Добавление значения по умолчанию для дат создания и обновления
ALTER TABLE room
    ALTER COLUMN created_at SET DEFAULT now(),
    ALTER COLUMN updated_at SET DEFAULT now();