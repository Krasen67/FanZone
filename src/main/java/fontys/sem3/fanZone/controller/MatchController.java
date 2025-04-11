package fontys.sem3.fanZone.controller;

import fontys.sem3.fanZone.domain.matchDTO.CreateMatchRequest;
import fontys.sem3.fanZone.domain.matchDTO.CreateMatchResponse;
import fontys.sem3.fanZone.domain.matchDTO.GetAllMatchesResponse;
import fontys.sem3.fanZone.domain.matchDTO.UpdateMatchRequest;
import fontys.sem3.fanZone.logicLayer.matchUCs.CreateMatchUseCase;
import fontys.sem3.fanZone.logicLayer.matchUCs.DeleteMatchUseCase;
import fontys.sem3.fanZone.logicLayer.matchUCs.GetMatchUseCase;
import fontys.sem3.fanZone.logicLayer.matchUCs.UpdateMatchUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("matches")
public class MatchController {
    private final CreateMatchUseCase createMatchUseCase;
    private final GetMatchUseCase getMatchUseCase;
    private final UpdateMatchUseCase updateMatchUseCase;
    private final DeleteMatchUseCase deleteMatchUseCase;

    @GetMapping
    public ResponseEntity<GetAllMatchesResponse> getMatches() {
        return ResponseEntity.ok(getMatchUseCase.getAllMatches());
    }
    @PostMapping
    public ResponseEntity<CreateMatchResponse> createMatch(@RequestBody @Valid CreateMatchRequest createMatchRequest) {
        CreateMatchResponse createMatchResponse= createMatchUseCase.createMatch(createMatchRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createMatchResponse);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable("id") long id) {
        deleteMatchUseCase.deleteMatch(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("{id}")
    public ResponseEntity<Void> updateMatch(@PathVariable("id") long id, @RequestBody @Valid UpdateMatchRequest updateMatchRequest) {
        updateMatchRequest.setId(id);
        updateMatchUseCase.updateMatch(updateMatchRequest);
        return ResponseEntity.noContent().build();
    }

}
