package fontys.sem3.fanzone.logiclayer.seatucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Seat;
import fontys.sem3.fanzone.domain.domainclasses.SeatSection;
import fontys.sem3.fanzone.domain.seatdto.GetSeatsForAMatchBySectionResponse;
import fontys.sem3.fanzone.logiclayer.seatucs.GetSeatsBySectionUseCase;
import fontys.sem3.fanzone.repository.SeatRepository;
import fontys.sem3.fanzone.repository.entities.SeatEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetSeatsBySectionUseCaseImpl implements GetSeatsBySectionUseCase {

    private final SeatRepository seatRepository;

    @Override
    public GetSeatsForAMatchBySectionResponse getSeatsBySection(Long matchId, String section) {
        SeatSection seatSection=convertSeatSection(section);
        List<SeatEntity> filteredSeats = seatRepository.findByMatch_IdAndSeatSection(matchId, seatSection);

        return GetSeatsForAMatchBySectionResponse.builder()
                .seats(convertSeats(filteredSeats))
                .build();
    }

    private List<Seat> convertSeats(List<SeatEntity> seatEntities) {
        List<Seat> seats=new ArrayList<>();

        for (SeatEntity seatEntity : seatEntities) {
            seats.add(Seat.builder()
                    .id(seatEntity.getId())
                    .label(seatEntity.getSeatLabel())
                    .isAvailable(seatEntity.isAvailable())
                    .seatSection(seatEntity.getSeatSection())
                    .matchId(seatEntity.getMatch().getId())
                    .build()) ;
        }
        return seats;
    }
    private SeatSection convertSeatSection(String seatSection) {
        return switch (seatSection.trim().toUpperCase()) {
            case "WEST" -> SeatSection.WEST;
            case "EAST" -> SeatSection.EAST;
            case "SOUTH" -> SeatSection.SOUTH;
            case "NORTH" -> SeatSection.NORTH;
            default -> null;
        };
    }
}
