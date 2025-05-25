package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.matchdto.*;
import fontys.sem3.fanzone.logiclayer.matchucs.CreateMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.DeleteMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.UpdateMatchUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetMatchByIdUseCase;
import fontys.sem3.fanzone.repository.MatchRepository;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@AllArgsConstructor
@RequestMapping("matches")
public class MatchController {
    private final CreateMatchUseCase createMatchUseCase;
    private final GetMatchUseCase getMatchUseCase;
    private final UpdateMatchUseCase updateMatchUseCase;
    private final DeleteMatchUseCase deleteMatchUseCase;
    private final GetMatchByIdUseCase getMatchByIdUseCase;

    @GetMapping
    public ResponseEntity<GetAllMatchesResponse> getMatches() {
        return ResponseEntity.ok(getMatchUseCase.getAllMatches());
    }
    @RolesAllowed("ADMIN")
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
    @GetMapping("{id}")
    public ResponseEntity<GetMatchByIdResponse> getMatchById(@PathVariable("id") long id) {
        return ResponseEntity.ok(getMatchByIdUseCase.getMatchById(id));
    }

}
