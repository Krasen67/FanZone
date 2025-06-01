package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.ticketdto.*;
import fontys.sem3.fanzone.logiclayer.ticketucs.*;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@AllArgsConstructor
@RequestMapping("/tickets")
public class TicketController {
    private final GetTicketUseCase getTicketUseCase;
    private final CreateTicketUseCase createTicketUseCase;
    private final DeleteTicketUseCase deleteTicketUseCase;
    private final UpdateTicketUseCase updateTicketUseCase;
    private final GetTicketBySeatIdUseCase getTicketBySeatIdUseCase;

    @GetMapping
    public ResponseEntity<GetAllTicketsResponse> getTickets() {
        return ResponseEntity.ok(getTicketUseCase.getTickets());
    }
    @GetMapping("{id}")
    public ResponseEntity<GetTicketBySeatIdResponse> getTicketBySeatId(@PathVariable("id") long id) {
        return ResponseEntity.ok(getTicketBySeatIdUseCase.getTicketBySeatId(id));
    }


    @RolesAllowed("ADMIN")
    @PostMapping
    public ResponseEntity<CreateTicketResponse> createTicket(@RequestBody @Valid CreateTicketRequest createTicketRequest) {
        CreateTicketResponse createTicketResponse= createTicketUseCase.createTicket(createTicketRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .contentType(MediaType.APPLICATION_JSON)
                .body(createTicketResponse);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable("id") long id) {
        deleteTicketUseCase.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("{id}")
    public ResponseEntity<Void> updateTicket(@PathVariable("id") long id, @RequestBody @Valid UpdateTicketRequest updateTicketRequest) {
        updateTicketRequest.setId(id);
        updateTicketUseCase.updateTicket(updateTicketRequest);
        return ResponseEntity.noContent().build();
    }
}
