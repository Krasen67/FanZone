package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.statisticsdto.MatchSalesStatisticResponse;
import fontys.sem3.fanzone.domain.statisticsdto.NumberOfUsersPerTypeResponse;
import fontys.sem3.fanzone.domain.statisticsdto.TeamsWithMostSalesResponse;
import fontys.sem3.fanzone.logiclayer.statisticsucs.GetMostPopularTeamsUseCase;
import fontys.sem3.fanzone.logiclayer.statisticsucs.GetNumberOfUserPerTypeUseCase;
import fontys.sem3.fanzone.logiclayer.statisticsucs.MatchSalesUseCase;
import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RolesAllowed("ADMIN")
@RequestMapping("/statistics")
public class StatisticsController {

    private GetNumberOfUserPerTypeUseCase getNumberOfUserPerTypeUseCase;
    private MatchSalesUseCase matchSalesUseCase;
    private GetMostPopularTeamsUseCase getMostPopularTeamsUseCase;

    @GetMapping("/userDistribution")
    public ResponseEntity<NumberOfUsersPerTypeResponse> getUserDistribution() {
        NumberOfUsersPerTypeResponse response = getNumberOfUserPerTypeUseCase.getNumberOfUserPerTypeUseCase();
        return ResponseEntity.ok(response);
    }
    @GetMapping("/matchSales")
    public ResponseEntity<List<MatchSalesStatisticResponse>> getMostSoldOutMatches() {
        List<MatchSalesStatisticResponse> response = matchSalesUseCase.getMostSoldOutMatches();
        return ResponseEntity.ok(response);
    }
    @GetMapping("/mostPopularTeams")
    public ResponseEntity<List<TeamsWithMostSalesResponse>> getMostPopularTeams() {
        List<TeamsWithMostSalesResponse> response = getMostPopularTeamsUseCase.getTeamsWhichSellTheMostTickets();
        return ResponseEntity.ok(response);
    }
}
