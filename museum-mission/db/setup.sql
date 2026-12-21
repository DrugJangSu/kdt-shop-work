CREATE DATABASE IF NOT EXISTS kdt_museum CHARACTER SET utf8mb4;
USE kdt_museum;

-- 전시실 (본문의 shop_member 자리)
CREATE TABLE IF NOT EXISTS museum_hall (
                                           id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                           code VARCHAR(16) NOT NULL UNIQUE,
    display_name VARCHAR(40) NOT NULL
    ) DEFAULT CHARACTER SET utf8mb4;

-- 전시 (본문의 shop_post 자리)
CREATE TABLE IF NOT EXISTS museum_exhibit (
                                              id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                              hall_id BIGINT NOT NULL,
                                              name VARCHAR(40) NOT NULL,
    description VARCHAR(160) NOT NULL,
    CONSTRAINT fk_museum_exhibit_hall FOREIGN KEY (hall_id) REFERENCES museum_hall(id)
    ) DEFAULT CHARACTER SET utf8mb4;

-- 전시실 2곳 (본문의 shop01 넣기 자리). 이미 있으면 건너뛴다.
INSERT INTO museum_hall (code, display_name)
SELECT 'ANNEX', '별관 전시실'
    WHERE NOT EXISTS (SELECT 1 FROM museum_hall WHERE code = 'ANNEX');

INSERT INTO museum_hall (code, display_name)
SELECT 'MAIN', '본관 전시실'
    WHERE NOT EXISTS (SELECT 1 FROM museum_hall WHERE code = 'MAIN');

USE kdt_museum;
SELECT DATABASE();
SHOW TABLES;
SELECT code, display_name FROM museum_hall ORDER BY code;
SELECT COUNT(*) AS exhibit_count FROM museum_exhibit;