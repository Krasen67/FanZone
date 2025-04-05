package fontys.sem3.fanZone.controller;

import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("teams")
@AllArgsConstructor
public class TeamController {
    private final SportApiService sportApiService;

    @GetMapping
    public ResponseEntity<List<Team>> getTeams(@RequestParam String league) {
        List<Team> teams = sportApiService.fetchTeams(league);
        return ResponseEntity.ok(teams);
    }
}
