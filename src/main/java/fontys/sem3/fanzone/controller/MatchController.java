package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.matchdto.*;
import fontys.sem3.fanzone.logiclayer.matchucs.*;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchByIdUseCase;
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
    private final GetMatchByIdUseCase getMatchByIdUseCase;
    private final GetMatchesWithoutTicketsUseCase getMatchesWithoutTicketsUseCase;
    private final GetMatchByTeamNameUseCase getMatchByTeamNameUseCase;
    private final GetMatchesByLeagueIdUseCase getMatchesByLeagueIdUseCase;
    private final GetUpcomingMatchesWIthAvailableSeatsUseCase getUpcomingMatchesWIthAvailableSeatsUseCase;
    private final GetFiveLastAddedMatchesUseCase getFiveLastAddedMatchesUseCase;

    @RolesAllowed("ADMIN")
    @PostMapping
    public ResponseEntity<CreateMatchResponse> createMatch(@RequestBody @Valid CreateMatchRequest createMatchRequest) {
        CreateMatchResponse createMatchResponse= createMatchUseCase.createMatch(createMatchRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createMatchResponse);
    }
    @GetMapping("{id}")
    public ResponseEntity<GetMatchByIdResponse> getMatchById(@PathVariable("id") long id) {
        return ResponseEntity.ok(getMatchByIdUseCase.getMatchById(id));
    }
    @GetMapping("matchesWithoutTickets")
    public ResponseEntity<GetMatchesWithoutTicketsResponse> getMatchesWithoutTickets() {
        return ResponseEntity.ok(getMatchesWithoutTicketsUseCase.getMatchesWithoutTicketsUseCase());
    }
    @PostMapping("getMatchByTeamName")
    public ResponseEntity<GetMatchByTeamNameResponse> getMatchByTeamName(
            @RequestBody @Valid GetMatchByTeamNameRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        request.setPage(page);
        request.setSize(size);

        GetMatchByTeamNameResponse response = getMatchByTeamNameUseCase.getMatchByTeamName(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("byLeague/{leagueId}")
    public ResponseEntity<GetMatchesByLeagueIdResponse> getMatchByLeagueId(
            @PathVariable("leagueId") Long leagueId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        GetMatchesByLeagueIdRequest request = GetMatchesByLeagueIdRequest.builder()
                .leagueId(leagueId)
                .page(page)
                .size(size)
                .build();

        GetMatchesByLeagueIdResponse response = getMatchesByLeagueIdUseCase.getMatchesByLeagueId(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("relevantMatches")
    public ResponseEntity<GetMatchesWIthAvailableSeatsAndFutureDateResponse> getMatchesWithAvailableSeatsAndFutureDate(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        GetMatchesWIthAvailableSeatsAndFutureDateRequest request = GetMatchesWIthAvailableSeatsAndFutureDateRequest.builder()
                .page(page)
                .size(size)
                .build();

        return ResponseEntity.ok(getUpcomingMatchesWIthAvailableSeatsUseCase.getUpcomingMatchesWithAvailableSeats(request));
    }

    @GetMapping("fiveLatestAddedMatches")
    public ResponseEntity<GetFiveLastMatchesResponse> getFiveLastMatchesAdded() {
        return ResponseEntity.ok(getFiveLastAddedMatchesUseCase.getFiveLastMatches());
    }

}
