-- Ticket Table
CREATE TABLE ticket (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,  -- Primary key for the ticket
                        price DOUBLE NOT NULL,                 -- Ticket price
                        date DATE NOT NULL,                    -- Date of the match or event
                        ticket_type VARCHAR(50) NOT NULL       -- Ticket type (VIP, Standard, etc.)
);

CREATE TABLE league (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                        league_name VARCHAR(100) NOT NULL UNIQUE
);
