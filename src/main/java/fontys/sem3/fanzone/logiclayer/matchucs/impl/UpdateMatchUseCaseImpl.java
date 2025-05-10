package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.matchdto.UpdateMatchRequest;
import fontys.sem3.fanzone.logiclayer.matchucs.UpdateMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UpdateMatchUseCaseImpl implements UpdateMatchUseCase {

    private MatchRepository matchRepository;

    @Transactional
    @Override
    public void updateMatch(UpdateMatchRequest updateMatchRequest) {
//        updateFields(updateMatchRequest);
    }

//    private void updateFields(UpdateMatchRequest updateMatchRequest) {
//        Optional<MatchEntity> optionalMatch = matchRepository.findById(updateMatchRequest.getId());
//
//        if (optionalMatch.isPresent()) {
//            MatchEntity matchEntity = optionalMatch.get();
//
//            matchEntity.setHomeTeamName(updateMatchRequest.getHomeTeam().getName());
//            matchEntity.setAwayTeamName(updateMatchRequest.getAwayTeam().getName());
//            matchEntity.setDate(updateMatchRequest.getDate());
//            matchEntity.setStadiumId(updateMatchRequest.getHomeTeam().getStadium().getId());
//
//            // No need to call save explicitly due to @Transactional
//        } else {
//            throw new RuntimeException("Match with ID " + updateMatchRequest.getId() + " not found.");
//        }
//    }

}
