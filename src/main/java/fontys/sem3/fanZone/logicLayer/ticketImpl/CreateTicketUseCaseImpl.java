package fontys.sem3.fanZone.logicLayer.ticketImpl;

import fontys.sem3.fanZone.domain.TicketType;
import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketResponse;
import fontys.sem3.fanZone.logicLayer.CreateTicketUseCase;
import fontys.sem3.fanZone.repository.TicketDBManager;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateTicketUseCaseImpl implements CreateTicketUseCase {
    private final TicketDBManager ticketDBManager;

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

        ticketDBManager.addTicket(ticketEntity);

        return ticketEntity;
    }

}
