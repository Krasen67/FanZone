-- Match Table
CREATE TABLE match_table (
                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             home_team_id BIGINT NOT NULL,             -- Home Team ID
                             away_team_id BIGINT NOT NULL,             -- Away Team ID
                             date DATE NOT NULL,
                             stadium_id BIGINT NOT NULL,                -- Stadium ID
                             CONSTRAINT fk_stadium FOREIGN KEY (stadium_id) REFERENCES stadium(id),
                             CONSTRAINT fk_away_team FOREIGN KEY (away_team_id) REFERENCES team(id),
                             CONSTRAINT fk_home_team FOREIGN KEY (home_team_id) REFERENCES team(id)
);