-- 1) Function
CREATE OR REPLACE FUNCTION get_available_seats(p_trip_id INTEGER)
RETURNS INTEGER
AS $$
DECLARE
    v_total  INTEGER;
    v_booked INTEGER;
BEGIN
    SELECT tr.total_seats INTO v_total
    FROM trip t
    JOIN train tr ON tr.train_id = t.train_id
    WHERE t.trip_id = p_trip_id;

    IF v_total IS NULL THEN
        RAISE EXCEPTION 'Trip % not found', p_trip_id;
    END IF;

    SELECT COUNT(*) INTO v_booked
    FROM ticket
    WHERE trip_id = p_trip_id
      AND status <> 'CANCELLED';

    RETURN v_total - v_booked;
END;
$$ LANGUAGE plpgsql;

-- 2) Stored Procedure
CREATE OR REPLACE PROCEDURE update_ticket_status(
    p_ticket_id  INTEGER,
    p_new_status VARCHAR
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE ticket
    SET status = p_new_status
    WHERE ticket_id = p_ticket_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Ticket % not found', p_ticket_id;
    END IF;
END;
$$;

-- 3) Indexes
CREATE INDEX IF NOT EXISTS idx_ticket_trip_id      ON ticket(trip_id);
CREATE INDEX IF NOT EXISTS idx_ticket_passenger_id ON ticket(passenger_id);
CREATE INDEX IF NOT EXISTS idx_ticket_status       ON ticket(status);
CREATE INDEX IF NOT EXISTS idx_trip_train_id       ON trip(train_id);
CREATE INDEX IF NOT EXISTS idx_trip_origin_dest    ON trip(origin_station_id, destination_station_id);
CREATE INDEX IF NOT EXISTS idx_phone_passenger_id  ON passenger_phone(passenger_id);

-- 4) Tests (examples)
-- SELECT get_available_seats(1);
-- CALL update_ticket_status(1, 'CANCELLED');
-- CALL update_ticket_status(9999, 'PAID');   -- should raise error