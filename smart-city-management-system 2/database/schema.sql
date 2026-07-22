-- Smart City Management Platform DDL Schema Definition (PostgreSQL / ANSI SQL)

CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    role VARCHAR(30) NOT NULL,
    department VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS complaints (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    category VARCHAR(50) NOT NULL,
    severity VARCHAR(20) NOT NULL,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    location_address VARCHAR(255),
    status VARCHAR(30) NOT NULL,
    submitted_by_user_id BIGINT REFERENCES users(id),
    assigned_to_user_id BIGINT REFERENCES users(id),
    department VARCHAR(100),
    resolution_notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS parking_lots (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(255) NOT NULL,
    total_spots INT NOT NULL,
    available_spots INT NOT NULL,
    hourly_rate DOUBLE PRECISION NOT NULL,
    status VARCHAR(30) NOT NULL,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION
);

CREATE TABLE IF NOT EXISTS parking_tickets (
    id BIGSERIAL PRIMARY KEY,
    ticket_number VARCHAR(50) UNIQUE NOT NULL,
    qr_code_data TEXT,
    parking_lot_id BIGINT REFERENCES parking_lots(id),
    vehicle_number VARCHAR(30) NOT NULL,
    issued_to_user_id BIGINT REFERENCES users(id),
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP,
    fee DOUBLE PRECISION,
    status VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS waste_bins (
    id BIGSERIAL PRIMARY KEY,
    bin_code VARCHAR(50) UNIQUE NOT NULL,
    location VARCHAR(255) NOT NULL,
    fill_level INT NOT NULL,
    status VARCHAR(30) NOT NULL,
    capacity_liters INT,
    last_emptied TIMESTAMP,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION
);

CREATE TABLE IF NOT EXISTS traffic_intersections (
    id BIGSERIAL PRIMARY KEY,
    intersection_name VARCHAR(100) NOT NULL,
    location VARCHAR(255) NOT NULL,
    signal_status VARCHAR(20) NOT NULL,
    congestion_level VARCHAR(30) NOT NULL,
    active_incidents_count INT DEFAULT 0,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS emergency_sos (
    id BIGSERIAL PRIMARY KEY,
    sos_code VARCHAR(50) UNIQUE NOT NULL,
    type VARCHAR(30) NOT NULL,
    description TEXT,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    location_address VARCHAR(255),
    status VARCHAR(30) NOT NULL,
    reported_by_user_id BIGINT REFERENCES users(id),
    responder_unit VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS street_light_grids (
    id BIGSERIAL PRIMARY KEY,
    grid_code VARCHAR(50) UNIQUE NOT NULL,
    zone_name VARCHAR(100) NOT NULL,
    total_lights INT NOT NULL,
    active_lights INT NOT NULL,
    operational_status VARCHAR(30) NOT NULL,
    energy_consumption_kwh DOUBLE PRECISION NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50),
    user_role VARCHAR(30),
    action VARCHAR(100) NOT NULL,
    entity_name VARCHAR(50),
    entity_id VARCHAR(50),
    details TEXT,
    ip_address VARCHAR(45),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
