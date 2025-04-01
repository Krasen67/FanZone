package fontys.sem3.fanZone.logicLayer.matchImpl;

import fontys.sem3.fanZone.domain.matchDTO.CreateMatchRequest;
import fontys.sem3.fanZone.domain.matchDTO.CreateMatchResponse;
import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.logicLayer.matchUseCase.CreateMatchUseCase;
import fontys.sem3.fanZone.repository.MatchDBManager;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import fontys.sem3.fanZone.repository.entities.TicketEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateMatchUseCaseImpl implements CreateMatchUseCase {

    private MatchDBManager matchDBManager;

    @Override
    public CreateMatchResponse createMatch(CreateMatchRequest request) {
        MatchEntity matchEntity=saveMatch(request);

        return CreateMatchResponse.builder()
                .matchId(matchEntity.getId())
                .build();
    }

    private MatchEntity saveMatch(CreateMatchRequest request) {
        MatchEntity matchEntity=MatchEntity.builder()
                .awayTeam(request.getAwayTeam())
                .homeTeam(request.getHomeTeam())
                .date(request.getDate())
                .stadium(request.getStadium())
                .build();

        matchDBManager.addMatch(matchEntity);

        return matchEntity;
    }
}
