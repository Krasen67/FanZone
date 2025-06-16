-- Create ticket table without foreign keys inside column definitions
CREATE TABLE ticket (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,  -- Primary key for the ticket
                        price DOUBLE NOT NULL,                  -- Ticket price
                        seat_id BIGINT NOT NULL,
                        match_id BIGINT NOT NULL
);

-- Create league table
CREATE TABLE league (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                        league_name VARCHAR(100) NOT NULL UNIQUE
);