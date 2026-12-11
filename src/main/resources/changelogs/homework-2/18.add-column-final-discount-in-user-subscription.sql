-- Добавил цену фикс скидку каждому пользователю,
-- чтобы у уже купивших абонемент не изменялась скидка.
ALTER TABLE user_subscription ADD COLUMN final_discount NUMERIC(3, 2) NOT NULL;
ALTER TABLE user_subscription ADD CONSTRAINT chk_final_discount
    CHECK (
        final_discount > 0 AND final_discount < 1
    );

COMMENT ON COLUMN user_subscription.final_discount IS 'Скидка для конкретного пользователя';