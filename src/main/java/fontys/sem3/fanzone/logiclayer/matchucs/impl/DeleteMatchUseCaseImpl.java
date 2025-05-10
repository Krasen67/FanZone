package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.logiclayer.matchucs.DeleteMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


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
