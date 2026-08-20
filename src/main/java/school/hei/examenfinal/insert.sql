INSERT INTO users (id, ref, first_name, last_name, email, phone) VALUES
                                                                     ('u1', 'USR-001', 'Rakoto', 'Andria', 'rakoto@mail.com', '0341234567'),
                                                                     ('u2', 'USR-002', 'Rasoa',  'Rabe',   'rasoa@mail.com',  '0339876543');

INSERT INTO cashflow (id, created_at, amount, user_id) VALUES
                                                           ('cf1', '2026-08-01 10:00:00+00', 150.00, 'u1'),
                                                           ('cf2', '2026-08-05 14:30:00+00', 50.00,  'u2'),
                                                           ('cf3', '2026-08-10 09:00:00+00', 89.90,  'u1'),
                                                           ('cf4', '2026-08-15 16:00:00+00', 200.00, 'u2');

INSERT INTO donation (id, comment) VALUES
                                       ('cf1', 'Don pour association X'),
                                       ('cf2', 'Don ponctuel');

INSERT INTO expense (id, reason, frequency) VALUES
                                                ('cf3', 'Achat matériel', 'NONE'),
                                                ('cf4', 'Abonnement logiciel', 'MONTHLY');