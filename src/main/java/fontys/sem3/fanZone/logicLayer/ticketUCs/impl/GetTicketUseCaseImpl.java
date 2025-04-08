package fontys.sem3.fanZone.logicLayer.ticketUCs.impl;

import fontys.sem3.fanZone.domain.Ticket;
import fontys.sem3.fanZone.domain.ticketDTO.GetAllTicketsResponse;
import fontys.sem3.fanZone.logicLayer.ticketUCs.GetTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.TicketRepository;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import javax.transaction.Transactional;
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
                    .date(ticket.getDate())
                    .ticketType(ticket.getTicketType())
                    .build();

            allTickets.add(convertedTicket);
        }
        return allTickets;
    }
}
