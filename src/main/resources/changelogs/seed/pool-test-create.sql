INSERT INTO user_credentials (id, login, password_hashed, role)
VALUES (1, 'seed_admin', 'seed-hash', 'ADMIN'),
       (2, 'seed_user',  'seed-hash', 'USER');

INSERT INTO app_user (id, credentials_id, first_name, middle_name, last_name, email, phone)
VALUES (1, 1, 'Админ',       NULL,        'Тестовый', 'seed_admin@example.com', '+70000000001'),
       (2, 2, 'Пользователь', 'Тестович',  'Тестовый', 'seed_user@example.com',  '+70000000002');

INSERT INTO room (id, code, name, floor, capacity, buffer_minutes,
                  opens_at, closes_at, type, hours_seat_cost, equipment)
VALUES (1, 'A-301', 'Переговорка «Альфа»', 3, 8, 15,
        TIME '09:00', TIME '21:00', 'FULL', 1200.00, ARRAY['проектор', 'маркерная доска']),
       (2, 'B-201', 'Коворкинг «Бета»',    2, 12, 0,
        TIME '08:00', TIME '22:00', 'PARTIAL', 350.00, ARRAY['Wi-Fi']);