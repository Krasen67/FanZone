package fontys.sem3.fanzone.logiclayer.ticketucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Seat;
import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import fontys.sem3.fanzone.domain.ticketdto.GetTicketBySeatIdResponse;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetTicketBySeatIdUseCase;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GetTicketBySeatIdUseCaseImpl implements GetTicketBySeatIdUseCase {

    private final TicketRepository ticketRepository;

    @Override
    public GetTicketBySeatIdResponse getTicketBySeatId(Long seatId) {
        TicketEntity ticketEntity = ticketRepository.findBySeatId(seatId);

        return GetTicketBySeatIdResponse.builder()
                .ticket(convertTicketEntity(ticketEntity))
                .build();
    }

    private Ticket convertTicketEntity(TicketEntity ticketEntity) {
        Seat seat = Seat.builder()
                .seatSection(ticketEntity.getSeat().getSeatSection())
                .label(ticketEntity.getSeat().getSeatLabel())
                .isAvailable(ticketEntity.getSeat().isAvailable())
                .matchId(ticketEntity.getMatch().getId())
                .build();

        return Ticket.builder()
                .id(ticketEntity.getId())
                .dateTime(ticketEntity.getDateAndTime())
                .seat(seat)
                .price(ticketEntity.getPrice())
                .build();
    }
}
