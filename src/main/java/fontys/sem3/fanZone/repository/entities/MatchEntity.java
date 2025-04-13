package fontys.sem3.fanZone.repository.entities;

import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.Year;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "match_table")
public class MatchEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @NotNull
    @Column(name = "away_team_name")
    private String awayTeamName;

    @NotNull
    @Column(name = "home_team_name")
    private String homeTeamName;

    @NotNull
    @Column(name = "date")
    private LocalDate date;

    @NotNull
    @Column(name = "stadium_id")
    private long stadiumId;
}
