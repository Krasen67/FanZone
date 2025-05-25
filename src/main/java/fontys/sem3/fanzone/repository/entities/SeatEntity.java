package fontys.sem3.fanzone.repository.entities;

import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import fontys.sem3.fanzone.domain.domainclasses.TicketType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "seat")
public class SeatEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @NotNull
    @Column(name = "label")
    private String seatLabel;

    @NotNull
    @Column(name = "section")
    @Enumerated(EnumType.STRING)
    private SeatSection seatSection;

    @NotNull
    @Column(name = "is_available")
    private boolean isAvailable;

    @ManyToOne
    @NotNull
    @JoinColumn(name="match_id")
    private MatchEntity match;
}
