-- Загружает учебную строку в client через DatabaseInitializer
INSERT INTO client (first_name, last_name, phone, email) VALUES
-- Значения одной учебной записи для предыдущего INSERT
('Иван', 'Смирнов', '+7-999-000-00-01', 'ivan.smirnov@example.com'),
-- Значения одной учебной записи для предыдущего INSERT
('Анна', 'Кузнецова', '+7-999-000-00-02', 'anna.kuznetsova@example.com'),
-- Значения одной учебной записи для предыдущего INSERT
('Петр', 'Орлов', '+7-999-000-00-03', 'petr.orlov@example.com');

-- Загружает учебную строку в security_guard через DatabaseInitializer
INSERT INTO security_guard (first_name, last_name, phone, qualification_rank) VALUES
-- Значения одной учебной записи для предыдущего INSERT
('Сергей', 'Волков', '+7-911-100-10-10', 'SENIOR_SHIFT'),
-- Значения одной учебной записи для предыдущего INSERT
('Михаил', 'Егоров', '+7-911-100-10-11', 'PERSONAL_GUARD'),
-- Значения одной учебной записи для предыдущего INSERT
('Дмитрий', 'Соколов', '+7-911-100-10-12', 'POST_GUARD');

-- Загружает учебную строку в facility через DatabaseInitializer
INSERT INTO facility (title, address, security_level) VALUES
-- Значения одной учебной записи для предыдущего INSERT
('Бизнес-центр Север', 'г. Москва, ул. Лесная, д. 8', 'HIGH'),
-- Значения одной учебной записи для предыдущего INSERT
('Склад Южный', 'г. Подольск, Домодедовское шоссе, д. 14', 'MEDIUM'),
-- Значения одной учебной записи для предыдущего INSERT
('Офис Лайт', 'г. Владимир, пр-т Ленина, д. 25', 'BASIC');

-- Загружает учебную строку в contract через DatabaseInitializer
INSERT INTO contract (client_id, guard_id, facility_id, start_date, end_date, monthly_fee, status) VALUES
-- Значения одной учебной записи для предыдущего INSERT
(1, 1, 1, DATE '2026-01-10', DATE '2026-12-31', 180000.00, 'ACTIVE'),
-- Значения одной учебной записи для предыдущего INSERT
(2, 2, 2, DATE '2026-02-01', DATE '2026-08-31', 125000.00, 'ACTIVE'),
-- Значения одной учебной записи для предыдущего INSERT
(3, 3, 3, DATE '2026-03-15', DATE '2026-09-15', 78000.00, 'PREPARATION'),
-- Значения одной учебной записи для предыдущего INSERT
(1, 2, 3, DATE '2026-04-01', DATE '2026-10-01', 92000.00, 'ACTIVE');
