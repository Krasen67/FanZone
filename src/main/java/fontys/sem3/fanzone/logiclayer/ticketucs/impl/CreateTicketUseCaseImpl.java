package fontys.sem3.fanzone.logiclayer.ticketucs.impl;

import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;
import fontys.sem3.fanzone.logiclayer.ticketucs.CreateTicketUseCase;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class CreateTicketUseCaseImpl implements CreateTicketUseCase {
    private final TicketRepository ticketRepository;

    @Transactional
    @Override
    public CreateTicketResponse createTicket(CreateTicketRequest createTicketRequest) {

        TicketEntity ticketEntity=saveTicket(createTicketRequest);

        return CreateTicketResponse.builder()
                .ticketId(ticketEntity.getId())
                .build();
    }
    private TicketEntity saveTicket(CreateTicketRequest createTicketRequest) {

        TicketEntity ticketEntity= TicketEntity.builder()
                .price(createTicketRequest.getPrice())
                .ticketType(createTicketRequest.getTicketType())
                .date(createTicketRequest.getDate())
                .build();

        ticketRepository.save(ticketEntity);

        return ticketEntity;
    }

}
