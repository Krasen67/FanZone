package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.logicLayer.matchUCs.DeleteMatchUseCase;
import fontys.sem3.fanZone.repository.MatchDBManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteMatchUseCaseImpl implements DeleteMatchUseCase {

    private MatchDBManager matchDBManager;

    @Override
    public void deleteMatch(long matchId) {
        matchDBManager.deleteMatchById(matchId);
    }
}
