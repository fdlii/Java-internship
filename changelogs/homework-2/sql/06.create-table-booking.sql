CREATE TABLE IF NOT EXISTS booking (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    room_id BIGINT NOT NULL,
    start_at TIMESTAMPTZ NOT NULL,
    end_at TIMESTAMPTZ NOT NULL,
    status VARCHAR(32) NOT NULL,
    capacity INTEGER NOT NULL,
    final_cost NUMERIC(9, 2) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT fk_user
            FOREIGN KEY (user_id)
            REFERENCES app_user(id)
            ON UPDATE CASCADE
            ON DELETE CASCADE,

    CONSTRAINT fk_room
                FOREIGN KEY (room_id)
                REFERENCES room(id)
                ON UPDATE CASCADE
                ON DELETE CASCADE
);

COMMENT ON TABLE booking IS 'Таблица, хранящая все бронирования.';
COMMENT ON COLUMN booking.status IS 'ACTIVE, EXPIRED, CANCELLED или PENDING (для эмуляции процесса оплаты в течение 10 минут).';
COMMENT ON COLUMN booking.capacity IS 'Сколько мест в комнате было забронировано.';
COMMENT ON COLUMN booking.final_cost IS 'Итоговая цена = цена за 1 место в час * число мест * число часов * (1 - абонементская скидка).';