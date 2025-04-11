package fontys.sem3.fanZone.controller;

import fontys.sem3.fanZone.domain.JsonDataDTO;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.logicLayer.converter.GetTeamByName;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCase;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCaseImplementation;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("teams")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class TeamController {
    private final SportApiUseCase sportApiUseCase;
    private final GetTeamByName getTeamByName;

    @GetMapping
    public ResponseEntity<List<Team>> getTeams(@RequestParam String league) {
        List<Team> teams = sportApiUseCase.fetchTeams(league);
        return ResponseEntity.ok(teams);
    }
    @GetMapping("/byname")
    public ResponseEntity<Team> getTeamByName(@RequestParam String name) {
        Team team = getTeamByName.teamConverter(name);
        return ResponseEntity.ok(team);
    }
}
