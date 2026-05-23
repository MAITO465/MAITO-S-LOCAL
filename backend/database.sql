CREATE DATABASE IF NOT EXISTS geo_tracking_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE geo_tracking_db;

CREATE TABLE device_location (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lat DOUBLE NOT NULL,
    lng DOUBLE NOT NULL,
    recorded_at DATETIME NOT NULL,
    device_id VARCHAR(100) NOT NULL
);
