-- Data migration generated from data.sql

-- =========================
-- SHIPMENTS
-- =========================

INSERT INTO shipment (id, created_at)
VALUES ('58099b10-28ed-4562-a640-9b8bd6c8cac2',
        TIMESTAMP '2026-08-07 10:00:00');

INSERT INTO shipment (id, created_at)
VALUES ('eb53abfd-29f9-4232-bfdc-94b8d14e382c',
        TIMESTAMP '2026-08-07 11:00:00');

-- =========================
-- INCOMES
-- =========================

INSERT INTO income (id,
                    shipment_id,
                    amount,
                    created_at)
VALUES ('51dddbe1-df19-454c-9a9c-d636d20d9b31',
        '58099b10-28ed-4562-a640-9b8bd6c8cac2',
        2500.00,
        TIMESTAMP '2026-08-07 10:10:00');

INSERT INTO income (id,
                    shipment_id,
                    amount,
                    description,
                    created_at)
VALUES ('76707cc3-a494-439b-8847-e6189ba18b2e',
        '58099b10-28ed-4562-a640-9b8bd6c8cac2',
        350.00,
        'Additional unloading',
        TIMESTAMP '2026-08-07 10:15:00');

INSERT INTO income (id,
                    shipment_id,
                    amount,
                    created_at)
VALUES ('ba0143f3-dea4-43ad-870d-0f718c4f248f',
        'eb53abfd-29f9-4232-bfdc-94b8d14e382c',
        1800.00,
        TIMESTAMP '2026-08-07 11:10:00');

-- =========================
-- COSTS
-- =========================

INSERT INTO cost (id,
                  shipment_id,
                  amount,
                  description,
                  created_at)
VALUES ('398fc76c-73c7-4040-90f7-1a64238ed5ee',
        '58099b10-28ed-4562-a640-9b8bd6c8cac2',
        600.00,
        'Fuel cost',
        TIMESTAMP '2026-08-07 10:20:00');

INSERT INTO cost (id,
                  shipment_id,
                  amount,
                  description,
                  created_at)
VALUES ('5addc90b-c5c6-4aad-a5a8-040a0b1f15b2',
        '58099b10-28ed-4562-a640-9b8bd6c8cac2',
        900.00,
        'Driver payment',
        TIMESTAMP '2026-08-07 10:30:00');

INSERT INTO cost (id,
                  shipment_id,
                  amount,
                  description,
                  created_at)
VALUES ('c07b8ed4-9b6b-421f-8737-82bf28f6b311',
        '58099b10-28ed-4562-a640-9b8bd6c8cac2',
        300.00,
        'Highway toll',
        TIMESTAMP '2026-08-07 10:40:00');

INSERT INTO cost (id,
                  shipment_id,
                  amount,
                  description,
                  created_at)
VALUES ('43b41ffc-9fb1-43ff-91a4-6ad419e0dc2d',
        'eb53abfd-29f9-4232-bfdc-94b8d14e382c',
        2100.00,
        'International freight',
        TIMESTAMP '2026-08-07 11:20:00');
