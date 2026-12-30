CREATE EXTENSION IF NOT EXISTS timescaledb;

CREATE TABLE vehicle_position (
    vehicle_id  bigint           NOT NULL REFERENCES vehicle (id),
    route_id    bigint           REFERENCES route (id),
    recorded_at timestamptz      NOT NULL,
    lat         double precision NOT NULL,
    lon         double precision NOT NULL,
    speed       double precision NOT NULL,
    PRIMARY KEY (vehicle_id, recorded_at)
);

SELECT create_hypertable('vehicle_position', by_range('recorded_at'));