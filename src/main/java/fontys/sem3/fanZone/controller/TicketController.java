package fontys.sem3.fanZone.controller;

import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketRequest;
import fontys.sem3.fanZone.domain.ticketDTO.CreateTicketResponse;
import fontys.sem3.fanZone.domain.ticketDTO.GetAllTicketsResponse;
import fontys.sem3.fanZone.domain.ticketDTO.UpdateTicketRequest;
import fontys.sem3.fanZone.logicLayer.ticketUseCase.CreateTicketUseCase;
import fontys.sem3.fanZone.logicLayer.ticketUseCase.DeleteTicketUseCase;
import fontys.sem3.fanZone.logicLayer.ticketUseCase.GetTicketUseCase;
import fontys.sem3.fanZone.logicLayer.ticketUseCase.UpdateTicketUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/tickets")
public class TicketController {
    private final GetTicketUseCase getTicketUseCase;
    private final CreateTicketUseCase createTicketUseCase;
    private final DeleteTicketUseCase deleteTicketUseCase;
    private final UpdateTicketUseCase updateTicketUseCase;

    @GetMapping
    public ResponseEntity<GetAllTicketsResponse> getTickets() {
        return ResponseEntity.ok(getTicketUseCase.getTickets());
    }
    @PostMapping
    public ResponseEntity<CreateTicketResponse> createTicket(@RequestBody @Valid CreateTicketRequest createTicketRequest) {
        CreateTicketResponse createTicketResponse= createTicketUseCase.createTicket(createTicketRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createTicketResponse);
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
