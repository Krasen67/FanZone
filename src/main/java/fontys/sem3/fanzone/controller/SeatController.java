package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.seatdto.GetSeatsForAMatchBySectionResponse;
import fontys.sem3.fanzone.logiclayer.seatucs.GetSeatsBySectionUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("seat")
@AllArgsConstructor
public class SeatController {

    private GetSeatsBySectionUseCase getSeatsBySectionUseCase;

    @GetMapping("/by-section")
    public ResponseEntity<GetSeatsForAMatchBySectionResponse> getSeatsByMatchIdAndSection(
            @RequestParam long matchId,
            @RequestParam String section
    ) {
        GetSeatsForAMatchBySectionResponse response=getSeatsBySectionUseCase.getSeatsBySection(matchId,section);
        return ResponseEntity.ok(response);
    }
}
