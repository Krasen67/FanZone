package fontys.sem3.fanzone.logiclayer.ticketucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Ticket;
import fontys.sem3.fanzone.domain.ticketdto.GetAllTicketsResponse;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetTicketUseCase;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetTicketUseCaseImpl implements GetTicketUseCase {
    private final TicketRepository ticketRepository;


    @Transactional
    @Override
    public GetAllTicketsResponse getTickets() {
        List<TicketEntity> tickets = ticketRepository.findAll();

        List<Ticket>allTickets= convertTickets(tickets);

        return GetAllTicketsResponse.builder()
                .tickets(allTickets)
                .build();
    }

    private List<Ticket> convertTickets(List<TicketEntity> tickets) {
        List<Ticket> allTickets = new ArrayList<>();

        for (TicketEntity ticket : tickets) {
            Ticket convertedTicket = Ticket.builder()
                    .id(ticket.getId())
                    .price(ticket.getPrice())
//                    .date(ticket.getDate())
//                    .ticketType(ticket.getTicketType())
                    .build();

            allTickets.add(convertedTicket);
        }
        return allTickets;
    }
}
