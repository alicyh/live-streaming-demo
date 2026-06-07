CREATE DATABASE IF NOT EXISTS live_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE live_system;

CREATE TABLE live_room (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100),
    stream_key VARCHAR(100),
    user_id BIGINT,
    status INT DEFAULT 0, -- 0: offline, 1: online
    create_time DATETIME
);
