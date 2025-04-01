package fontys.sem3.fanZone.repository;

import fontys.sem3.fanZone.repository.entities.MatchEntity;

import java.util.List;

public interface MatchDBManager {
    List<MatchEntity> getAllMatches();
    void addMatch(MatchEntity match);
    MatchEntity getMatchById(long id);
    void deleteMatchById(long id);
}
