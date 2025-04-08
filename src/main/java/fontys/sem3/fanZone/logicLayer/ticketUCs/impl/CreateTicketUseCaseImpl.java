package fontys.sem3.fanZone.logicLayer.ticketUCs.impl;

import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketResponse;
import fontys.sem3.fanZone.logicLayer.ticketUCs.CreateTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.TicketRepository;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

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
