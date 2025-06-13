package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.domainclasses.League;
import fontys.sem3.fanzone.domain.domainclasses.Team;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByIdResponse;
import fontys.sem3.fanzone.domain.teamdto.GetTeamByLeagueResponse;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamByIdUseCase;
import fontys.sem3.fanzone.logiclayer.teamucs.GetTeamsByLeagueUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;


import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class TeamControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private GetTeamsByLeagueUseCase getTeamsByLeague;

    @MockBean
    private GetTeamByIdUseCase getTeamById;
    @Autowired
    private GetTeamsByLeagueUseCase getTeamsByLeagueUseCase;

    @Test
    public void getTeamsByLeague() throws Exception {
        League league = League.builder()
                .id(1L)
                .name("La Liga")
                .build();

        // Arrange
        GetTeamByLeagueResponse response = GetTeamByLeagueResponse.builder()
                .teams(List.of(
                        Team.builder()
                                .id(1L)
                                .name("Barcelona")
                                .abbreviation("Bar")
                                .logoURL("example.com/logo.png")
                                .build(),
                        Team.builder()
                                .id(2L)
                                .name("PSV")
                                .abbreviation("PSV")
                                .logoURL("example.com/logo.png")
                                .build()
                ))
                .build();

        String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");


        when(getTeamsByLeague.getTeamsByLeague(league.getId())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/teams/league/" + league.getId())
                .header("Authorization", "Bearer " + token)
                .contentType(APPLICATION_JSON_VALUE))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                   "teams": [
                     {"id": 1, "name": "Barcelona", "abbreviation": "Bar", "logoURL": "example.com/logo.png"},
                     {"id": 2, "name": "PSV", "abbreviation": "PSV", "logoURL": "example.com/logo.png"}
                   ]
                 }
            """));

        // Verify
        verify(getTeamsByLeagueUseCase).getTeamsByLeague(league.getId());
        verifyNoInteractions(getTeamById);
    }

    @Test
    public void getTeamsById() throws Exception {
        Team team= Team.builder()
                .id(1L)
                .name("Barcelona")
                .abbreviation("Bar")
                .logoURL("example.com/logo.png")
                .yearFormed(123)
                .build();

        // Arrange
        GetTeamByIdResponse response = GetTeamByIdResponse.builder()
                        .team(team)
                .build();

        when(getTeamById.getTeamById(team.getId())).thenReturn(response);

        String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");


        // Act & Assert
        mockMvc.perform(get("/teams/" + team.getId())
                .header("Authorization", "Bearer " + token)
                .contentType(APPLICATION_JSON_VALUE))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                   "team": 
                     {"id": 1, "name": "Barcelona", "abbreviation": "Bar", "logoURL": "example.com/logo.png", "yearFormed": 123}
                 }
            """));

        // Verify
        verify(getTeamById).getTeamById(team.getId());
        verifyNoInteractions(getTeamsByLeagueUseCase);
    }

}