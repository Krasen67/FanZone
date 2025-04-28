-- Create Stadium table
CREATE TABLE stadium (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(255) NOT NULL,
                         location VARCHAR(255) NOT NULL,
                         capacity INT NOT NULL
);

-- Create Team table
CREATE TABLE team (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(255) NOT NULL UNIQUE ,
                      abbreviation VARCHAR(255),
                      stadium_id BIGINT NOT NULL,
                      year_formed BIGINT NOT NULL,
                      logo_URL VARCHAR(255) NOT NULL,
                      league_id BIGINT NOT NULL,
                      CONSTRAINT fk_team_stadium FOREIGN KEY (stadium_id) REFERENCES stadium(id) ON DELETE CASCADE,
                      CONSTRAINT fk_team_league FOREIGN KEY (league_id) REFERENCES league(id)
);
