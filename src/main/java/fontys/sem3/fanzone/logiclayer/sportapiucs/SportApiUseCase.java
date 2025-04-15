package fontys.sem3.fanzone.logiclayer.sportapiucs;

import fontys.sem3.fanzone.domain.JsonDataDTO;
import fontys.sem3.fanzone.domain.Stadium;
import fontys.sem3.fanzone.domain.Team;

import java.util.List;

public interface SportApiUseCase {
    public List<Team> fetchTeams(String leagueName);
    public JsonDataDTO fetchTeamByName(String teamName);
    public Stadium fetchStadiumById(int stadiumId);
}
