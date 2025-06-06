package fontys.sem3.fanzone.logiclayer.ticketucs.impl;


import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;
import fontys.sem3.fanzone.domain.websocketsdto.NotificationMessage;
import fontys.sem3.fanzone.logiclayer.seatucs.impl.GenerateSeatUseCaseImpl;
import fontys.sem3.fanzone.logiclayer.ticketucs.CreateTicketUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.SeatRepository;
import fontys.sem3.fanzone.repository.TicketRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.SeatEntity;
import fontys.sem3.fanzone.repository.entities.TicketEntity;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@AllArgsConstructor
public class CreateTicketUseCaseImpl implements CreateTicketUseCase {
    private final TicketRepository ticketRepository;
    private GenerateSeatUseCaseImpl generateSeatUseCase;
    private final SeatRepository seatRepository;
    private final MatchRepository matchRepository;
    private final SimpMessagingTemplate messagingTemplate;


    @Transactional
    @Override
    public CreateTicketResponse createTicket(CreateTicketRequest createTicketRequest) {

        return saveTicket(createTicketRequest);
    }

    private CreateTicketResponse saveTicket(CreateTicketRequest createTicketRequest) {
        System.out.println("Looking for match with ID: " + createTicketRequest.getMatchId());

        MatchEntity match = matchRepository.findById(createTicketRequest.getMatchId())
                .orElseThrow(() -> new EntityNotFoundException("Match not found"));

        // Generate seats if they don't exist
        generateSeatUseCase.generateSeats(createTicketRequest.getMatchId());

        List<SeatEntity> allSeats= seatRepository.findByMatch_Id(createTicketRequest.getMatchId());

        int totalCapacity = match.getHomeTeam().getStadium().getCapacity();

        for(SeatEntity seat : allSeats) {
            TicketEntity ticket = TicketEntity.builder()
                    .price(createTicketRequest.getPrice())
                    .dateAndTime(createTicketRequest.getDateTime())
                    .seat(seat)
                    .match(match)
                    .build();

            ticketRepository.save(ticket);
        }

        messagingTemplate.convertAndSend("/topic/publicmessages",
                new NotificationMessage(
                        "New tickets 🎫  available for " + match.getHomeTeam().getName() +
                                " vs " + match.getAwayTeam().getName() + " now!"
                ));

        return getCreateTicketResponse(createTicketRequest.getMatchId());
    }

    private CreateTicketResponse getCreateTicketResponse(Long matchId) {
        List<Integer> ticketIds= new ArrayList<>();
        List<TicketEntity> tickets = ticketRepository.findByMatch_Id(matchId);

        for(TicketEntity ticket : tickets) {
            ticketIds.add((int)ticket.getId());
        }

        return CreateTicketResponse.builder()
                .ticketIds(ticketIds)
                .build();
    }
}
