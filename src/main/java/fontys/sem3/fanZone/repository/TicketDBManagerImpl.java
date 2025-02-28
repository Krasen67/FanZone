package fontys.sem3.fanZone.repository;

import fontys.sem3.fanZone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@AllArgsConstructor
public class TicketDBManagerImpl implements TicketDBManager {
    private static long NEXT_ID = 1;

    private List<TicketEntity> tickets;

    public TicketDBManagerImpl() {
        this.tickets = new ArrayList<>();
    }

    @Override
    public List<TicketEntity> getAllTickets() {
        return tickets;
    }

    @Override
    public void addTicket(TicketEntity ticket) {
        ticket.setId(NEXT_ID);
        NEXT_ID++;
        tickets.add(ticket);
    }

    @Override
    public TicketEntity getTicketById(long id) {
        for (TicketEntity ticket : tickets) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }
        return null;
    }

    @Override
    public void deleteTicketById(long id) {
        tickets.remove(getTicketById(id));
    }
}
