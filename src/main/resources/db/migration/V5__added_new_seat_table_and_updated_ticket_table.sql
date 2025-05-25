-- 1. Create seat table WITHOUT ticket_id column
CREATE TABLE seat (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      label VARCHAR(255) NOT NULL,
                      section VARCHAR(50) NOT NULL,
                      is_available BOOLEAN NOT NULL,
                      match_id BIGINT NOT NULL,
                      CONSTRAINT fk_seat_match
                          FOREIGN KEY (match_id) REFERENCES match_table(id)
                              ON DELETE CASCADE
                              ON UPDATE CASCADE
);



-- 3. Add foreign key constraints to ticket table
ALTER TABLE ticket
    ADD CONSTRAINT fk_ticket_seat
        FOREIGN KEY (seat_id) REFERENCES seat(id)
            ON DELETE CASCADE
            ON UPDATE CASCADE;

ALTER TABLE ticket
    ADD CONSTRAINT fk_ticket_match
        FOREIGN KEY (match_id) REFERENCES match_table(id)
            ON DELETE CASCADE
            ON UPDATE CASCADE;

