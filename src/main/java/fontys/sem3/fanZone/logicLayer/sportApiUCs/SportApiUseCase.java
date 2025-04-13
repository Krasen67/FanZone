package fontys.sem3.fanZone.logicLayer.sportApiUCs;

import fontys.sem3.fanZone.domain.JsonDataDTO;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;

import java.util.List;

public interface SportApiUseCase {
    public List<Team> fetchTeams(String leagueName);
    public JsonDataDTO fetchTeamByName(String teamName);
    public Stadium fetchStadiumById(int stadiumId);
}
