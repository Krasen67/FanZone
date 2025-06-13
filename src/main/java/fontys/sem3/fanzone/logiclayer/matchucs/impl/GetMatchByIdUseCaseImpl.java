package fontys.sem3.fanzone.logiclayer.matchucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.Match;
import fontys.sem3.fanzone.domain.domainclasses.Stadium;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.matchdto.GetMatchByIdResponse;
import fontys.sem3.fanzone.logiclayer.converters.MatchConverter;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchByIdUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import fontys.sem3.fanzone.repository.entities.MatchEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GetMatchByIdUseCaseImpl implements GetMatchByIdUseCase {

    private final MatchRepository matchRepository;

    @Override
    public GetMatchByIdResponse getMatchById(Long id) {
        MatchEntity match = matchRepository.findById(id).orElse(null);


        return GetMatchByIdResponse.builder()
                .match(convertMatch(match))
                .build();
    }

    private Match convertMatch(MatchEntity matchEntity) {
        Stadium homeStadium=Stadium.builder()
                .id(matchEntity.getHomeTeam().getStadium().getId())
                .name(matchEntity.getHomeTeam().getStadium().getName())
                .capacity(matchEntity.getHomeTeam().getStadium().getCapacity())
                .location(matchEntity.getHomeTeam().getStadium().getLocation())
                .build();

        Stadium awayStadium=Stadium.builder()
                .id(matchEntity.getAwayTeam().getStadium().getId())
                .name(matchEntity.getAwayTeam().getStadium().getName())
                .capacity(matchEntity.getAwayTeam().getStadium().getCapacity())
                .location(matchEntity.getAwayTeam().getStadium().getLocation())
                .build();

        Team homeTeam = Team.builder()
                .id(matchEntity.getHomeTeam().getId())
                .name(matchEntity.getHomeTeam().getName())
                .stadium(homeStadium)
                .logoURL(matchEntity.getHomeTeam().getLogoURL())
                .abbreviation(matchEntity.getHomeTeam().getAbbreviation())
                .yearFormed(matchEntity.getHomeTeam().getYearFormed())
                .build();

        Team awayTeam = Team.builder()
                .id(matchEntity.getAwayTeam().getId())
                .name(matchEntity.getAwayTeam().getName())
                .stadium(awayStadium)
                .logoURL(matchEntity.getAwayTeam().getLogoURL())
                .abbreviation(matchEntity.getAwayTeam().getAbbreviation())
                .yearFormed(matchEntity.getAwayTeam().getYearFormed())
                .build();

        return Match.builder()
                .id(matchEntity.getId())
                .homeTeam(homeTeam)
                .awayTeam(awayTeam)
                .stadium(homeStadium)
                .date(matchEntity.getDate())
                .build();
    }
}
