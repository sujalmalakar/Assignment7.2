DROP DATABASE IF EXISTS currency_converter;

CREATE DATABASE currency_converter;

USE currency_converter;

CREATE TABLE Currency (
    abbreviation VARCHAR(3) NOT NULL,
    name VARCHAR(50) NOT NULL,
    rate_to_usd DECIMAL(12, 6) NOT NULL,
    PRIMARY KEY (abbreviation)
);

INSERT INTO Currency (abbreviation, name, rate_to_usd) VALUES
('USD', 'US Dollar', 1.000000),
('EUR', 'Euro', 1.084300),
('GBP', 'British Pound', 1.300600),
('INR', 'Indian Rupee', 0.010770),
('AUD', 'Australian Dollar', 0.662650),
('CAD', 'Canadian Dollar', 0.701410),
('CHF', 'Swiss Franc', 1.178100),
('JPY', 'Japanese Yen', 0.006219),
('CNY', 'Chinese Yuan', 0.150250),
('SGD', 'Singapore Dollar', 0.772920);

DROP USER IF EXISTS 'appuser'@'localhost';

CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'password';

GRANT SELECT ON currency_converter.* TO 'appuser'@'localhost';
