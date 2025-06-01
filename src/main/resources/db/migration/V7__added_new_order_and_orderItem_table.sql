-- V1__Create_order_and_order_item_tables.sql

CREATE TABLE order_table (
                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             user_id BIGINT NOT NULL,
                             ordered_at TIMESTAMP NOT NULL,
                             CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES user_table(id)
);


CREATE TABLE order_item (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            order_id BIGINT NOT NULL,
                            ticket_id BIGINT NOT NULL UNIQUE,
                            CONSTRAINT fk_order_item_order FOREIGN KEY (order_id) REFERENCES order_table(id),
                            CONSTRAINT fk_order_item_ticket FOREIGN KEY (ticket_id) REFERENCES ticket(id)
);
