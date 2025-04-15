package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.TicketType;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@DataJpaTest
class TicketRepositoryTestIT {

    @Autowired
    private TicketRepository ticketRepository;

    @Test
    public void saveTicket(){
        TicketEntity ticket = new TicketEntity();
        ticket.setPrice(12.99);
        ticket.setDate(LocalDate.of(2020, 1, 1));
        ticket.setTicketType(TicketType.General);

        TicketEntity savedTicket=ticketRepository.save(ticket);

        Optional<TicketEntity> found = ticketRepository.findById(savedTicket.getId());

        Assertions.assertTrue(found.isPresent());
        Assertions.assertEquals(savedTicket.getId(), found.get().getId());
    }

    @Test
    public void deleteTicketById(){
        TicketEntity ticket = new TicketEntity();
        ticket.setPrice(12.99);
        ticket.setDate(LocalDate.of(2020, 1, 1));
        ticket.setTicketType(TicketType.General);

        TicketEntity savedTicket=ticketRepository.save(ticket);

        ticketRepository.deleteById(savedTicket.getId());

        Optional<TicketEntity> found = ticketRepository.findById(savedTicket.getId());

        Assertions.assertFalse(found.isPresent());
    }
    @Test
    public void findAllTickets(){
        TicketEntity ticket1 = new TicketEntity();
        ticket1.setPrice(12.99);
        ticket1.setDate(LocalDate.of(2020, 1, 1));
        ticket1.setTicketType(TicketType.General);

        TicketEntity ticket2 = new TicketEntity();
        ticket2.setPrice(15.99);
        ticket2.setDate(LocalDate.of(2020, 1, 1));
        ticket2.setTicketType(TicketType.VIP);

        TicketEntity savedTicket1=ticketRepository.save(ticket1);
        TicketEntity savedTicket2=ticketRepository.save(ticket2);

        List<TicketEntity> savedTickets=ticketRepository.findAll();

        Assertions.assertEquals(2, savedTickets.size());
        Assertions.assertEquals(savedTicket1.getId(), savedTickets.get(0).getId());
        Assertions.assertEquals(savedTicket2.getId(), savedTickets.get(1).getId());
    }
    @Test
    public void findAllTicketsWhenEmpty(){
        TicketEntity ticket1 = new TicketEntity();
        ticket1.setPrice(12.99);
        ticket1.setDate(LocalDate.of(2020, 1, 1));
        ticket1.setTicketType(TicketType.General);

        TicketEntity ticket2 = new TicketEntity();
        ticket2.setPrice(15.99);
        ticket2.setDate(LocalDate.of(2020, 1, 1));
        ticket2.setTicketType(TicketType.VIP);


        List<TicketEntity> savedTickets=ticketRepository.findAll();

        Assertions.assertTrue(savedTickets.isEmpty());
    }

}