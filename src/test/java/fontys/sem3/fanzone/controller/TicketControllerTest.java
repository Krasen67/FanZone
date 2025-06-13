package fontys.sem3.fanzone.controller;


import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;
import fontys.sem3.fanzone.domain.ticketdto.GetTicketBySeatIdResponse;
import fontys.sem3.fanzone.domain.ticketdto.UpdateTicketRequest;
import fontys.sem3.fanzone.logiclayer.ticketucs.CreateTicketUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetTicketBySeatIdUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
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
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class TicketControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private CreateTicketUseCase createTicketUseCase;

    @MockBean
    private GetTicketBySeatIdUseCase getTicketBySeatIdUseCase;



//    @Test
//    void createTicket() throws Exception {
//        CreateTicketRequest request = CreateTicketRequest.builder()
//                .price(12.99)
//                .dateTime(LocalDateTime.of(2025, 6, 15, 18, 30, 0))
//                .matchId(1L)
//                .build();
//
//        CreateTicketResponse response = CreateTicketResponse.builder()
//                .ticketIds(List.of(1,2,3))
//                .build();
//
//
//        String token = jwtTokenService.generateAccessToken(1L, "ADMIN");
//
//
//        when(createTicketUseCase.createTicket(request)).thenReturn(response);
//
//        mockMvc.perform(post("/tickets")
//                        .header("Authorization", "Bearer " + token)
//                        .contentType(APPLICATION_JSON_VALUE)
//                        .content("""
//                            {
//                              "price": 12.99,
//                              "dateTime": "2025-06-15T18:30:00",
//                              "matchId": 1
//                            }
//                            """))
//                .andDo(print())
//                .andExpect(status().isCreated())
////                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
//                .andExpect(content().json("""
//                    {
//                      "ticketIds": [1, 2, 3]
//                    }
//            """));
//
//        verify(createTicketUseCase).createTicket(eq(request));
//        verifyNoInteractions(getTicketBySeatIdUseCase);
//    }

    @Test
    public void setGetTicketBySeatIdUseCase() throws Exception {
        User user = User.builder()
                .id(1L)
                .username("test")
                .password("test")
                .role(UserRole.CUSTOMER)
                .isActive(true)
                .build();

        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Stadium awayStadium = Stadium.builder()
                .id(1L)
                .name("Stadium")
                .location("London")
                .capacity(1234)
                .build();

        Team homeTeamEntity=Team.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("BAR")
                .stadium(homeStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        Team awayTeamEntity=Team.builder()
                .id(2L)
                .name("PSV")
                .abbreviation("PSV")
                .stadium(awayStadium)
                .yearFormed(1234)
                .logoURL("http/asd")
                .build();

        Match match = Match.builder()
                .awayTeam(awayTeamEntity)
                .homeTeam(homeTeamEntity)
                .date(LocalDate.of(2020, 1, 1))
                .stadium(homeStadium)
                .build();

        Seat seatEntity = Seat.builder()
                .id(1L)
                .label("label")
                .isAvailable(true)
                .matchId(match.getId())
                .seatSection(SeatSection.EAST)
                .build();

        Ticket ticket = Ticket.builder()
                .id(1L)
                .price(30)
                .dateTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .seat(seatEntity)
                .match(match)
                .build();

        String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");


        GetTicketBySeatIdResponse response = GetTicketBySeatIdResponse.builder()
                .ticket(ticket)
                .build();


        when(getTicketBySeatIdUseCase.getTicketBySeatId(seatEntity.getId())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/tickets/" + seatEntity.getId())
                .header("Authorization", "Bearer " + token)
                .contentType(APPLICATION_JSON_VALUE))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "ticket": {
                    "id": 1,
                    "price": 30.0,
                    "dateTime": "2025-07-01T15:30:00",
                    "seat": {
                      "id": 1,
                      "label": "label",
                      "seatSection": "EAST",
                      "matchId": 0,
                      "available": true
                    }
                  }
                }
                """));

        // Verify
        verify(getTicketBySeatIdUseCase).getTicketBySeatId(eq(seatEntity.getId()));
        verifyNoInteractions(createTicketUseCase);
    }
}