package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.domain.matchdto.CreateMatchResponse;
import fontys.sem3.fanzone.domain.matchdto.GetAllMatchesResponse;
import fontys.sem3.fanzone.domain.ticketdto.GetAllTicketsResponse;
import fontys.sem3.fanzone.logiclayer.matchucs.CreateMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.DeleteMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.GetMatchUseCase;
import fontys.sem3.fanzone.logiclayer.matchucs.UpdateMatchUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.DeleteTicketUseCase;
import fontys.sem3.fanzone.logiclayer.ticketucs.GetTicketUseCase;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class MatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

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
    void createMatch() {
    }

    @Test
    void deleteMatch() {
    }

    @Test
    void updateMatch() {
    }
}