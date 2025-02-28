package fontys.sem3.fanZone.repository;

import fontys.sem3.fanZone.repository.entities.TicketEntity;

import java.util.List;

public interface TicketDBManager {
    List<TicketEntity> getAllTickets();
    void addTicket(TicketEntity ticket);
    TicketEntity getTicketById(long id);
    void deleteTicketById(long id);
}
