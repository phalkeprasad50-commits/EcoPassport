CREATE TABLE manufacturers
(
    id UUID PRIMARY KEY,

    name VARCHAR(255) NOT NULL,

    registration_number VARCHAR(100) UNIQUE NOT NULL,

    industry VARCHAR(100) NOT NULL,

    website VARCHAR(255),

    email VARCHAR(255) UNIQUE NOT NULL,

    phone VARCHAR(30) NOT NULL,

    country VARCHAR(100) NOT NULL,

    verification_status VARCHAR(30) NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL
);