package fontys.sem3.fanzone.repository;

import fontys.sem3.fanzone.domain.TicketType;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@DataJpaTest
class TicketRepositoryTestIT {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private TicketRepository ticketRepository;

    @Test
    public void saveTicket(){
        TicketEntity ticket = new TicketEntity();
        ticket.setPrice(12.99);
        ticket.setDate(LocalDate.of(2020, 1, 1));
        ticket.setTicketType(TicketType.General);

        TicketEntity savedTicket=ticketRepository.save(ticket);

        TicketEntity found = entityManager.find(TicketEntity.class, savedTicket.getId());

        Assertions.assertNotNull(found);
        Assertions.assertEquals(savedTicket.getId(), found.getId());
        Assertions.assertEquals(12.99, found.getPrice());
        Assertions.assertEquals(LocalDate.of(2020, 1, 1), found.getDate());
        Assertions.assertEquals(TicketType.General, found.getTicketType());
    }

    @Test
    public void deleteTicketById(){
        TicketEntity ticket = new TicketEntity();
        ticket.setPrice(12.99);
        ticket.setDate(LocalDate.of(2020, 1, 1));
        ticket.setTicketType(TicketType.General);

        entityManager.persist(ticket);
        entityManager.flush();

        Long ticketId = ticket.getId();

        ticketRepository.deleteById(ticketId);
        entityManager.flush();

        TicketEntity found = entityManager.find(TicketEntity.class,ticketId);

        Assertions.assertNull(found);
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

        entityManager.persist(ticket1);
        entityManager.persist(ticket2);

        List<TicketEntity> savedTickets=ticketRepository.findAll();

        Assertions.assertEquals(2, savedTickets.size());
        Assertions.assertEquals(ticket1.getId(), savedTickets.get(0).getId());
        Assertions.assertEquals(ticket2.getId(), savedTickets.get(1).getId());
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