package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.teamdto.GetTeamByIdResponse;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByLeagueResponse;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamByIdUseCase;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamsByLeagueUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("teams")
public class TeamController {
    private GetTeamsByLeagueUseCase getTeamsByLeague;
    private GetTeamByIdUseCase getTeamById;

    @GetMapping("/league/{id}")
    public ResponseEntity<GetTeamByLeagueResponse> getTeamsByLeague(@PathVariable("id") Long leagueId) {
        GetTeamByLeagueResponse response = getTeamsByLeague.getTeamsByLeague(leagueId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<GetTeamByIdResponse> getTeamsById(@PathVariable("id") Long teamId) {
        GetTeamByIdResponse response = getTeamById.getTeamById(teamId);
        return ResponseEntity.ok(response);
    }
}
