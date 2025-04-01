package fontys.sem3.fanZone.logicLayer.matchImpl;

import fontys.sem3.fanZone.domain.matchDTO.UpdateMatchRequest;
import fontys.sem3.fanZone.logicLayer.matchUseCase.UpdateMatchUseCase;
import fontys.sem3.fanZone.repository.MatchDBManager;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateMatchUseCaseImpl implements UpdateMatchUseCase {

    private MatchDBManager matchDBManager;

    @Override
    public void updateMatch(UpdateMatchRequest updateMatchRequest) {
        updateFields(updateMatchRequest);
    }

    private void updateFields(UpdateMatchRequest updateMatchRequest) {
        MatchEntity matchEntity=matchDBManager.getMatchById(updateMatchRequest.getId());

        matchEntity.setAwayTeam(updateMatchRequest.getAwayTeam());
        matchEntity.setHomeTeam(updateMatchRequest.getHomeTeam());
        matchEntity.setDate(updateMatchRequest.getDate());
        matchEntity.setStadium(updateMatchRequest.getStadium());


    }
}
