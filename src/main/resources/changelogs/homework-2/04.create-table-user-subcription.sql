CREATE TABLE IF NOT EXISTS user_subscription (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    subscription_id BIGINT NOT NULL,
    expires_at TIMESTAMPTZ NOT NULL,
    number_of_month INTEGER NOT NULL,
    final_cost INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT fk_user
            FOREIGN KEY (user_id)
            REFERENCES app_user(id)
            ON UPDATE CASCADE
            ON DELETE CASCADE,

    CONSTRAINT fk_subscription
                FOREIGN KEY (subscription_id)
                REFERENCES subscription(id)
                ON UPDATE CASCADE
                ON DELETE CASCADE
);

COMMENT ON TABLE user_subscription IS 'Таблица, связывающая пользователя и его абонемент.';
COMMENT ON COLUMN user_subscription.expires_at IS 'Срок истечения абонемента.';
COMMENT ON COLUMN user_subscription.number_of_month IS 'Числа месяцев, на который берётся абонемент.';
COMMENT ON COLUMN user_subscription.final_cost IS 'Общая сумма = число месяцев * стоимость абонемента(добавлять ли в базу, если это вычисляемое поле?).';