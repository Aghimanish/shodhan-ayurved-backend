-- Create categories table
CREATE TABLE categories (
    id BIGSERIAL,
    name VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(1000)
);