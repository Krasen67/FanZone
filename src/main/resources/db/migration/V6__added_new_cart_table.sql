CREATE TABLE cart_item (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           user_id BIGINT NOT NULL,
                           ticket_id BIGINT NOT NULL UNIQUE,

                           CONSTRAINT fk_cartitem_user FOREIGN KEY (user_id) REFERENCES user_table(id),
                           CONSTRAINT fk_cartitem_ticket FOREIGN KEY (ticket_id) REFERENCES ticket(id)
)