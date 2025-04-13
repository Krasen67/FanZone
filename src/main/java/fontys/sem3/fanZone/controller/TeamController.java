package fontys.sem3.fanZone.controller;

import fontys.sem3.fanZone.domain.JsonDataDTO;
import fontys.sem3.fanZone.domain.Stadium;
import fontys.sem3.fanZone.domain.Team;
import fontys.sem3.fanZone.logicLayer.sportApiUCs.SportApiUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Year;
import java.util.List;

@RestController
@RequestMapping("teams")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class TeamController {
    private final SportApiUseCase sportApiUseCase;

    @GetMapping
    public ResponseEntity<List<Team>> getTeams(@RequestParam String league) {
        List<Team> teams = sportApiUseCase.fetchTeams(league);
        return ResponseEntity.ok(teams);
    }
    @GetMapping("/byname")
    public ResponseEntity<Team> getTeamByName(@RequestParam String name) {
        JsonDataDTO teamInformation = sportApiUseCase.fetchTeamByName(name);

        Stadium stadium= Stadium.builder()
                .id(teamInformation.getStadiumId())
                .name(teamInformation.getName())
                .location(teamInformation.getLocation())
                .capacity(teamInformation.getCapacity())
                .build();

        Team team= Team.builder()
                .name(teamInformation.getName())
                .abbreviation(teamInformation.getAbbreviation())
                .stadium(stadium)
                .yearFormed(Year.parse(teamInformation.getYearFormed()))
                .logoURL(teamInformation.getLogoURL())
                .build();


        return ResponseEntity.ok(team);
    }
    @GetMapping("/byId")
    public ResponseEntity<Stadium> getStadiumById(@RequestParam int id) {
        Stadium stadium=sportApiUseCase.fetchStadiumById(id);
        return ResponseEntity.ok(stadium);
    }
}
