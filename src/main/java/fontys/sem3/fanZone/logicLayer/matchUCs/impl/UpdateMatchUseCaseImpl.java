package fontys.sem3.fanZone.logicLayer.matchUCs.impl;

import fontys.sem3.fanZone.domain.matchDTO.UpdateMatchRequest;
import fontys.sem3.fanZone.logicLayer.matchUCs.UpdateMatchUseCase;
import fontys.sem3.fanZone.repository.MatchDBManager;
import fontys.sem3.fanZone.repository.MatchRepository;
import fontys.sem3.fanZone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UpdateMatchUseCaseImpl implements UpdateMatchUseCase {

    private MatchRepository matchRepository;

    @Transactional
    @Override
    public void updateMatch(UpdateMatchRequest updateMatchRequest) {
        updateFields(updateMatchRequest);
    }

    private void updateFields(UpdateMatchRequest updateMatchRequest) {
        Optional<MatchEntity> optionalMatch = matchRepository.findById(updateMatchRequest.getId());

        if (optionalMatch.isPresent()) {
            MatchEntity matchEntity = optionalMatch.get();

            matchEntity.setHomeTeamName(updateMatchRequest.getHomeTeam().getName());
            matchEntity.setAwayTeamName(updateMatchRequest.getAwayTeam().getName());
            matchEntity.setDate(updateMatchRequest.getDate());
            matchEntity.setStadiumId(updateMatchRequest.getHomeTeam().getStadium().getId());

            // No need to call save explicitly due to @Transactional
        } else {
            throw new RuntimeException("Match with ID " + updateMatchRequest.getId() + " not found.");
        }
    }

}
