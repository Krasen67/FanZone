package fontys.sem3.fanzone.repository.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="team")
public class TeamEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @NotNull
    @Column(name = "name")
    private String name;

    @Column(name = "abbreviation")
    private String abbreviation;

    @NotNull
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "stadium_id")
    private StadiumEntity stadium;

    @NotNull
    @Column(name = "year_formed")
    private int yearFormed;

    @NotNull
    @Column(name = "logo_URL")
    private String logoURL;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "league_id", nullable = false)
    private LeagueEntity league;
}

