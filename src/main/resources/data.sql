INSERT INTO part (id, name, category) VALUES (1, 'Frame A', 'Frame');
INSERT INTO part (id, name, category) VALUES (2, 'Tyre X', 'Tyre');

INSERT INTO part_price (id, part_id, price, effective_from)
VALUES (1, 1, 2000, '2026-01-01');

INSERT INTO part_price (id, part_id, price, effective_from)
VALUES (2, 2, 300, '2026-01-01');