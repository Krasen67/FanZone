package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.logicLayer.matchUCs.DeleteMatchUseCase;
import fontys.sem3.fanZone.repository.MatchDBManager;
import fontys.sem3.fanZone.repository.MatchRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@AllArgsConstructor
public class DeleteMatchUseCaseImpl implements DeleteMatchUseCase {

    private MatchRepository matchRepository;

    @Transactional
    @Override
    public void deleteMatch(long matchId) {
        matchRepository.deleteById(matchId);
    }
}
