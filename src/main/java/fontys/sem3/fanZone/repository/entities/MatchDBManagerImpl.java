package fontys.sem3.fanZone.repository.entities;

import fontys.sem3.fanZone.repository.MatchDBManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class MatchDBManagerImpl implements MatchDBManager {
    private static long NEXT_ID = 1;

    private List<MatchEntity> matches;

    @Override
    public List<MatchEntity> getAllMatches() {
        return matches;
    }

    @Override
    public void addMatch(MatchEntity match) {
        match.setId(NEXT_ID);
        NEXT_ID++;
        matches.add(match);
    }

    @Override
    public MatchEntity getMatchById(long id) {
        for (MatchEntity match : matches) {
            if (match.getId() == id) {
                return match;
            }
        }
        return null;
    }

    @Override
    public void deleteMatchById(long id) {
        matches.remove(getMatchById(id));
    }
}
