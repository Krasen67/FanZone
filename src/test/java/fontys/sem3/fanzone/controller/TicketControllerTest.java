package fontys.sem3.fanzone.controller;


import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.domain.ticketdto.GetAllTicketsResponse;
import fontys.sem3.fanzone.domain.ticketdto.UpdateTicketRequest;
import fontys.sem3.fanzone.logiclayer.ticketucs.CreateTicketUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.DeleteTicketUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetTicketUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.UpdateTicketUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class TicketControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private CreateTicketUseCase createTicketUseCase;

    @MockBean
    private DeleteTicketUseCase deleteTicketUseCase;

    @MockBean
    private UpdateTicketUseCase updateTicketUseCase;

    @MockBean
    private GetTicketUseCase getTicketUseCase;


//    @Test
//    void createTicket() throws Exception {
//        CreateTicketRequest ticket = CreateTicketRequest.builder()
//                .price(12.99)
//                .date(LocalDate.parse("2026-02-24"))
//                .ticketType(TicketType.VIP)
//                .build();
//
//        CreateTicketResponse response = CreateTicketResponse.builder()
//                .ticketId(1L)
//                .build();
//
//
//        String token = jwtTokenService.generateToken(1L, "ADMIN");
//
//
//        when(createTicketUseCase.createTicket(ticket)).thenReturn(response);
//
//        mockMvc.perform(post("/tickets")
//                        .header("Authorization", "Bearer " + token)
//                        .contentType(APPLICATION_JSON_VALUE)
//                        .content("""
//                                {
//                                                             "price": 12.99,
//                                                             "date": "2026-02-24",
//                                                             "ticketType": "VIP"
//                                }
//                    """))
//                .andDo(print())
//                .andExpect(status().isCreated())
//                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
//                .andExpect(content().json("""
//                {
//                  "ticketId": 1
//                }
//            """));
//
//        verify(createTicketUseCase).createTicket(eq(ticket));
//        verifyNoInteractions(deleteTicketUseCase);
//        verifyNoInteractions(updateTicketUseCase);
//        verifyNoInteractions(getTicketUseCase);
//    }

//    @Test
//    public void getTickets() throws Exception {
//
//        Match match
//
//        Seat seat = Seat.builder()
//                .id(1L)
//                .matchId(1L)
//                .seatSection(SeatSection.EAST)
//                .isAvailable(true)
//                .label("label")
//                .build();
//
//
//        Ticket ticket = Ticket.builder()
//                .id(1L)
//                .price(12.99)
//                .dateTime(LocalDateTime.parse("2026-02-24T00:00:00"))
//                .seat(seat)
//                .match()
//                .build();
//
//
//        GetAllTicketsResponse response = GetAllTicketsResponse.builder()
//                .tickets(List.of(ticket))
//                .build();
//
//
//        when(getTicketUseCase.getTickets()).thenReturn(response);
//
//        // Act & Assert
//        mockMvc.perform(get("/tickets"))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
//                .andExpect(content().json("""
//                {
//                   "tickets": [
//                              {"id": 1, "price": 12.99, "date": "2026-02-24"}
//                   ]
//                 }
//            """));
//
//        // Verify
//        verify(getTicketUseCase).getTickets();
//        verifyNoInteractions(createTicketUseCase);
//        verifyNoInteractions(deleteTicketUseCase);
//        verifyNoInteractions(updateTicketUseCase);
//    }

    @Test
    public void deleteTicket() throws Exception {
        // Assuming ticketId 1 exists and you want to delete it
        long ticketId = 1L;

        // Act & Assert
        mockMvc.perform(delete("/tickets/{id}", ticketId))
                .andDo(print())
                .andExpect(status().isNoContent()); // Expecting a 204 No Content status

        // Verify that deleteTicketUseCase.deleteTicket was called with the correct ticketId
        verify(deleteTicketUseCase).deleteTicket(ticketId);
        verifyNoInteractions(createTicketUseCase);
        verifyNoInteractions(updateTicketUseCase);
        verifyNoInteractions(getTicketUseCase);
    }

    @Test
    void updateTicket() throws Exception {
        // Arrange: Prepare the mock response
        UpdateTicketRequest ticket = UpdateTicketRequest.builder()
                .id(1L)
                .price(15.99)
                .date(LocalDate.parse("2026-03-01"))
                .ticketType(TicketType.VIP)
                .build();

        String requestBody = """
            {
                "price": 15.99,
                "date": "2026-03-01",
                "ticketType": "VIP"
            }
    """;

        // Act: Perform the PUT request
        mockMvc.perform(put("/tickets/{id}", ticket.getId())
                        .contentType(APPLICATION_JSON_VALUE)
                        .content(requestBody))
                .andDo(print())
                .andExpect(status().isNoContent()) // Expecting 204 No Content
                .andExpect(content().string(""));  // Expecting an empty body

        // Assert: Verify no interaction with any mocked service
        verify(updateTicketUseCase).updateTicket(ticket);
    }
}