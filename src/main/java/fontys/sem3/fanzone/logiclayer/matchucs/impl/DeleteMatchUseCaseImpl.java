package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.logiclayer.matchucs.DeleteMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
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
