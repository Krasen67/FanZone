package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchRequest;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchResponse;
import fontys.sem3.fanzone.domain.matchdto.GetAllMatchesResponse;
import fontys.sem3.fanzone.domain.matchdto.UpdateMatchRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;
import fontys.sem3.fanzone.logiclayer.matchucs.CreateMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.DeleteMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.UpdateMatchUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class MatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private GetMatchUseCase getMatchUseCase;

    @MockBean
    private CreateMatchUseCase createMatchUseCase;

    @MockBean
    private DeleteMatchUseCase deleteMatchUseCase;

    @MockBean
    private UpdateMatchUseCase updateMatchUseCase;


    @Test
    public void getMatches() throws Exception {

        Stadium homeStadium = Stadium.builder()
                .id(1L)
                .name("homeStadium")
                .location("homeStadium")
                .capacity(123)
                .build();

        Stadium awayStadium = Stadium.builder()
                .id(1L)
                .name("awayStadium")
                .location("awayStadium")
                .capacity(123)
                .build();

        Team homeTeam = Team.builder()
                .id(1L)
                .name("Home")
                .abbreviation("HM")
                .logoURL("logo.fontys.io")
                .yearFormed(123)
                .stadium(homeStadium)
                .build();

        Team awayTeam = Team.builder()
                .id(1L)
                .name("Away")
                .abbreviation("AW")
                .logoURL("logo.fontys.io")
                .yearFormed(123)
                .stadium(awayStadium)
                .build();

        Match match = Match.builder()
                .id(1L)
                .awayTeam(awayTeam)
                .homeTeam(homeTeam)
                .stadium(homeTeam.getStadium())
                .date(LocalDate.parse("2026-02-24"))
                .build();

        GetAllMatchesResponse response = GetAllMatchesResponse.builder()
                .allMatches(List.of(match))
                .build();

        when(getMatchUseCase.getAllMatches()).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/matches"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                   "allMatches": [
                              {"id": 1}
                   ]
                 }
            """));

        // Verify
        verify(getMatchUseCase).getAllMatches();
        verifyNoInteractions(createMatchUseCase);
        verifyNoInteractions(deleteMatchUseCase);
        verifyNoInteractions(updateMatchUseCase);
    }

    @Test
    void createMatch() throws Exception {
        CreateMatchRequest match = CreateMatchRequest.builder()
                .awayTeamId(1L)
                .homeTeamId(2L)
                .stadiumId(2L)
                .date(LocalDate.parse("2026-02-24"))
                .build();

        CreateMatchResponse createMatchResponse = CreateMatchResponse.builder()
                .matchId(1L)
                .build();


        String token = jwtTokenService.generateToken(1L, "ADMIN");


        when(createMatchUseCase.createMatch(match)).thenReturn(createMatchResponse);

        mockMvc.perform(post("/matches")
                        .header("Authorization", "Bearer " + token)
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "awayTeamId": 1,
                          "homeTeamId": "2",
                          "stadiumId": "2",
                          "date": "2026-02-24"
                        }
                    """))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "matchId": 1
                }
            """));

        verify(createMatchUseCase).createMatch(eq(match));
        verifyNoInteractions(deleteMatchUseCase);
        verifyNoInteractions(updateMatchUseCase);
        verifyNoInteractions(getMatchUseCase);
    }

    @Test
    public void deleteMatch() throws Exception {
        // Assuming ticketId 1 exists and you want to delete it
        long matchId = 1L;

        // Act & Assert
        mockMvc.perform(delete("/matches/{id}", matchId))
                .andDo(print())
                .andExpect(status().isNoContent()); // Expecting a 204 No Content status

        // Verify that deleteTicketUseCase.deleteTicket was called with the correct ticketId
        verify(deleteMatchUseCase).deleteMatch(eq(matchId));
        verifyNoInteractions(createMatchUseCase);
        verifyNoInteractions(updateMatchUseCase);
        verifyNoInteractions(getMatchUseCase);
    }

    @Test
    void updateMatch() throws Exception {
        // Arrange: Prepare the mock response
        UpdateMatchRequest match = UpdateMatchRequest.builder()
                .id(1L)
                .awayTeamId(1L)
                .homeTeamId(2L)
                .stadiumId(2L)
                .date(LocalDate.parse("2026-02-24"))
                .build();

        String requestBody = """
            {
                "id": 1,
                "awayTeamId": 1,
                "homeTeamId": 2,
                "stadiumId": 2,
                "date": "2026-02-24"
            }
    """;

        // Act: Perform the PUT request
        mockMvc.perform(put("/matches/{id}", match.getId())
                        .contentType(APPLICATION_JSON_VALUE)
                        .content(requestBody))
                .andDo(print())
                .andExpect(status().isNoContent()) // Expecting 204 No Content
                .andExpect(content().string(""));  // Expecting an empty body

        // Assert: Verify no interaction with any mocked service
        verify(updateMatchUseCase).updateMatch(eq(match));
    }
}