package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.UpdateMatchRequest;
import fontys.sem3.fanzone.logiclayer.matchucs.UpdateMatchUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.StadiumRepository;
import fontys.sem3.fanzone.repository.TeamRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import fontys.sem3.fanzone.repository.entities.StadiumEntity;
import fontys.sem3.fanzone.repository.entities.TeamEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UpdateMatchUseCaseImpl implements UpdateMatchUseCase {

    private MatchRepository matchRepository;
    private TeamRepository teamRepository;
    private StadiumRepository stadiumRepository;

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
//            matchEntity.setHomeTeam(getMatchEntityById(updateMatchRequest.getHomeTeamId()));
//            matchEntity.setAwayTeam(getMatchEntityById(updateMatchRequest.getAwayTeamId()));
//            matchEntity.setDate(updateMatchRequest.getDate());
//            matchEntity.setStadium(getStadiumById(updateMatchRequest.getStadiumId()));
//
//            // No need to call save explicitly due to @Transactional
//        } else {
//            throw new RuntimeException("Match with ID " + updateMatchRequest.getId() + " not found.");
//        }
//    }
//
//    private TeamEntity getMatchEntityById(Long id) {
//        Optional<TeamEntity> optionalMatch = teamRepository.findById(id);
//
//        if (optionalMatch.isPresent()) {
//            return optionalMatch.get();
//        }
//        return null;
//    }
//
//    private StadiumEntity getStadiumById(Long id) {
//        Optional<StadiumEntity> optionalMatch = stadiumRepository.findById(id);
//
//        if (optionalMatch.isPresent()) {
//            return optionalMatch.get();
//        }
//        return null;
//    }

}
