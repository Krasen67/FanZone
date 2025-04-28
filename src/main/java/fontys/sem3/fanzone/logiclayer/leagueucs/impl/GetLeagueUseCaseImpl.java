package fontys.sem3.fanzone.logiclayer.leagueucs.impl;

import fontys.sem3.fanzone.domain.domainclasses.League;
import fontys.sem3.fanzone.domain.leaguedto.GetAllLeaguesResponse;
import fontys.sem3.fanzone.logiclayer.leagueucs.GetLeagueUseCase;
import fontys.sem3.fanzone.repository.LeagueRepository;
import fontys.sem3.fanzone.repository.entities.LeagueEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class GetLeagueUseCaseImpl implements GetLeagueUseCase {
    private LeagueRepository leagueRepository;


    @Transactional
    @Override
    public GetAllLeaguesResponse getAllLeagues() {
        List<League> leagues = new ArrayList<>();

        List<LeagueEntity> leagueEntities = leagueRepository.findAll();

        leagues=convertLeagues(leagueEntities);

        return GetAllLeaguesResponse.builder()
                .leagues(leagues)
                .build();
    }

    private List<League> convertLeagues(List<LeagueEntity> leagueEntities) {
        List<League> leagues = new ArrayList<>();

        for (LeagueEntity leagueEntity : leagueEntities) {
            League league =League.builder()
                    .id(leagueEntity.getId())
                    .name(leagueEntity.getLeagueName())
                    .build();

            leagues.add(league);
        }
        return leagues;
    }
}
