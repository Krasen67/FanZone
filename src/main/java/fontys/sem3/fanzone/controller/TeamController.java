package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.teamdto.GetTeamByIdResponse;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByLeagueResponse;
import fontys.sem3.fanzone.domain.ticketdto.UpdateTicketRequest;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamByIdUseCase;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamsByLeagueUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("teams")
public class TeamController {
    private GetTeamsByLeagueUseCase getTeamsByLeague;
    private GetTeamByIdUseCase getTeamById;

    @GetMapping("/league/{id}")
    public ResponseEntity<GetTeamByLeagueResponse> GetTeamsByLeague(@PathVariable("id") Long leagueId) {
        GetTeamByLeagueResponse response = getTeamsByLeague.getTeamsByLeague(leagueId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<GetTeamByIdResponse> GetTeamsById(@PathVariable("id") Long teamId) {
        GetTeamByIdResponse response = getTeamById.getTeamById(teamId);
        return ResponseEntity.ok(response);
    }
}
