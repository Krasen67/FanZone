-- Ticket Table
CREATE TABLE ticket (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,  -- Primary key for the ticket
                        price DOUBLE NOT NULL,                 -- Ticket price
                        date DATE NOT NULL,                    -- Date of the match or event
                        ticket_type VARCHAR(50) NOT NULL       -- Ticket type (VIP, Standard, etc.)
);

-- Match Table
CREATE TABLE `match` (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       away_team_name VARCHAR(100) NOT NULL,  -- Team name (from API)
                       home_team_name VARCHAR(100) NOT NULL,  -- Team name (from API)
                       date DATE NOT NULL,
                       stadium_id INT NOT NULL                -- Stadium ID (5-digit number)
);
