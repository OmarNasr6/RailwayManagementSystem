-- Standard View
CREATE OR REPLACE VIEW trip_details_view AS
SELECT
    t.trip_id,
    tr.train_number,
    tr.train_type,
    os.station_name AS origin_station,
    os.city AS origin_city,
    ds.station_name AS destination_station,
    ds.city AS destination_city,
    t.departure_time,
    t.arrival_time,
    t.ticket_price
FROM trip t
JOIN train tr ON t.train_id = tr.train_id
JOIN station os ON t.origin_station_id = os.station_id
JOIN station ds ON t.destination_station_id = ds.station_id;

-- Display Standard View
SELECT * FROM trip_details_view;

-- Materialized View
CREATE MATERIALIZED VIEW trip_details_materialized AS
SELECT
    t.trip_id,
    tr.train_number,
    tr.train_type,
    os.station_name AS origin_station,
    os.city AS origin_city,
    ds.station_name AS destination_station,
    ds.city AS destination_city,
    t.departure_time,
    t.arrival_time,
    t.ticket_price
FROM trip t
JOIN train tr ON t.train_id = tr.train_id
JOIN station os ON t.origin_station_id = os.station_id
JOIN station ds ON t.destination_station_id = ds.station_id;

-- Display Materialized View
SELECT * FROM trip_details_materialized;
