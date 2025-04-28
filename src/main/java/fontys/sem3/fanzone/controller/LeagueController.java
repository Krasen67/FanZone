package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.leaguedto.GetAllLeaguesResponse;
import fontys.sem3.fanzone.logiclayer.leagueucs.GetLeagueUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("leagues")
public class LeagueController {
    private GetLeagueUseCase getLeagueUseCase;

    @GetMapping
    public ResponseEntity<GetAllLeaguesResponse> getMatches() {
        return ResponseEntity.ok(getLeagueUseCase.getAllLeagues());
    }
}
