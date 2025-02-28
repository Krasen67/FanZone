package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.entityLayer.Ticket;
import fontys.sem3.fanZone.entityLayer.ticketDTO.GetAllTicketsResponse;
import fontys.sem3.fanZone.logicLayer.GetTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetTicketUseCaseImpl implements GetTicketUseCase {
    private final TicketDBManager ticketDB;


    @Override
    public GetAllTicketsResponse getTickets() {
        List<TicketEntity> tickets = ticketDB.getAllTickets();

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
                    .dateAndTime(ticket.getDateAndTime())
                    .ticketType(ticket.getTicketType())
                    .build();

            allTickets.add(convertedTicket);
        }

        return allTickets;
    }
}
