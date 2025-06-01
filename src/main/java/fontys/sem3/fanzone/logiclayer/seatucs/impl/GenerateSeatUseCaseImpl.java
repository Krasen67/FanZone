package fontys.sem3.fanzone.logiclayer.seatucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Seat;
import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.SeatRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.SeatEntity;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;



@Service
@AllArgsConstructor
public class GenerateSeatUseCaseImpl {

    private final SeatRepository seatRepository;
    private final MatchRepository matchRepository;

    public void generateSeats(Long matchId) {
        MatchEntity match = getMatchById(matchId);
        int seatCountsPerSection = match.getStadium().getCapacity() / 4;

        for (SeatSection section : SeatSection.values()) {
            char sectionInitial = section.name().charAt(0);

            for(int i=1; i <= seatCountsPerSection; i++){
                String seatLabel = String.format("%s-%03d", sectionInitial, i);

                Seat seat = Seat.builder()
                        .label(seatLabel)
                        .seatSection(section)
                        .isAvailable(true)
                        .matchId(match.getId())
                        .build();

                seatRepository.save(convertSeat(seat, match));
            }
        }
    }

    private SeatEntity convertSeat(Seat seat,MatchEntity match) {
        return SeatEntity.builder()
                .seatLabel(seat.getLabel())
                .seatSection(seat.getSeatSection())
                .match(match)
                .isAvailable(seat.isAvailable())
                .build();
    }

    private MatchEntity getMatchById(Long matchId) {
        return matchRepository.findById(matchId).orElseThrow(EntityNotFoundException::new);
    }
}
