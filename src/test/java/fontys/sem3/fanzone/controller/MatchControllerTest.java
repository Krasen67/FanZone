package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.domainclasses.*;
import fontys.sem3.fanzone.domain.matchdto.*;
import fontys.sem3.fanzone.logiclayer.matchucs.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class MatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private CreateMatchUseCase createMatchUseCase;

    @MockBean
    private GetMatchByIdUseCase getMatchByIdUseCase;

    @MockBean
    private GetMatchesWithoutTicketsUseCase getMatchesWithoutTicketsUseCase;

    @MockBean
    private GetMatchByTeamNameUseCase getMatchByTeamNameUseCase;

    @MockBean
    private GetMatchesByLeagueIdUseCase getMatchesByLeagueIdUseCase;

    @MockBean
    private GetFiveLastAddedMatchesUseCase getFiveLastAddedMatchesUseCase;


    @Test
    void createMatch() throws Exception {
        CreateMatchRequest match = CreateMatchRequest.builder()
                .awayTeamId(1L)
                .homeTeamId(2L)
                .stadiumId(2L)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        CreateMatchResponse createMatchResponse = CreateMatchResponse.builder()
                .matchId(1L)
                .build();


        String token = jwtTokenService.generateAccessToken(1L, "ADMIN");


        when(createMatchUseCase.createMatch(match)).thenReturn(createMatchResponse);

        mockMvc.perform(post("/matches")
                        .header("Authorization", "Bearer " + token)
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "awayTeamId": 1,
                          "homeTeamId": "2",
                          "stadiumId": "2",
                          "dateAndTime": "2025-07-01T15:30:00"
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

        verify(createMatchUseCase).createMatch(match);
    }

    @Test
    void getMatchById() throws Exception {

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
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        GetMatchByIdResponse response = GetMatchByIdResponse.builder()
                .match(match)
                .build();

        when(getMatchByIdUseCase.getMatchById(match.getId())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/matches/" + match.getId()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "match": {
                    "id": 1,
                    "homeTeam": {
                      "id": 1,
                      "name": "Home",
                      "abbreviation": "HM",
                      "logoURL": "logo.fontys.io",
                      "yearFormed": 123,
                      "stadium": {
                        "id": 1,
                        "name": "homeStadium",
                        "location": "homeStadium",
                        "capacity": 123
                      }
                    },
                    "awayTeam": {
                      "id": 1,
                      "name": "Away",
                      "abbreviation": "AW",
                      "logoURL": "logo.fontys.io",
                      "yearFormed": 123,
                      "stadium": {
                        "id": 1,
                        "name": "awayStadium",
                        "location": "awayStadium",
                        "capacity": 123
                      }
                    },
                    "stadium": {
                      "id": 1,
                      "name": "homeStadium",
                      "location": "homeStadium",
                      "capacity": 123
                    },
                    "dateAndTime": "2025-07-01T15:30:00"
                  }
                }
                """));

        // Verify
        verify(getMatchByIdUseCase).getMatchById(eq(match.getId()));
        verifyNoInteractions(createMatchUseCase);
    }

    @Test
    void setGetMatchesWithoutTicketsUseCase() throws Exception {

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
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        GetMatchesWithoutTicketsResponse response = GetMatchesWithoutTicketsResponse.builder()
                .matches(List.of(match))
                .build();

        when(getMatchesWithoutTicketsUseCase.getMatchesWithoutTicketsUseCase()).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/matches/matchesWithoutTickets"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
            {
              "matches": [
                {
                  "id": 1,
                  "homeTeam": {
                    "id": 1,
                    "name": "Home",
                    "abbreviation": "HM",
                    "logoURL": "logo.fontys.io",
                    "yearFormed": 123,
                    "stadium": {
                      "id": 1,
                      "name": "homeStadium",
                      "location": "homeStadium",
                      "capacity": 123
                    }
                  },
                  "awayTeam": {
                    "id": 1,
                    "name": "Away",
                    "abbreviation": "AW",
                    "logoURL": "logo.fontys.io",
                    "yearFormed": 123,
                    "stadium": {
                      "id": 1,
                      "name": "awayStadium",
                      "location": "awayStadium",
                      "capacity": 123
                    }
                  },
                  "stadium": {
                    "id": 1,
                    "name": "homeStadium",
                    "location": "homeStadium",
                    "capacity": 123
                  },
                  "dateAndTime": "2025-07-01T15:30:00"
                }
              ]
            }
            """));

        // Verify
        verify(getMatchesWithoutTicketsUseCase).getMatchesWithoutTicketsUseCase();
        verifyNoInteractions(createMatchUseCase);
        verifyNoInteractions(getMatchByIdUseCase);
    }

    @Test
    void getMatchByTeamName() throws Exception {
        // Arrange
        Stadium stadium = Stadium.builder()
                .id(1L)
                .name("Test Stadium")
                .location("Test Location")
                .capacity(10000)
                .build();

        Team team = Team.builder()
                .id(1L)
                .name("Test Team")
                .abbreviation("TT")
                .logoURL("logo.test.com")
                .yearFormed(2000)
                .stadium(stadium)
                .build();

        Match match = Match.builder()
                .id(1L)
                .homeTeam(team)
                .awayTeam(team)
                .stadium(stadium)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        GetMatchByTeamNameResponse response = GetMatchByTeamNameResponse.builder()
                .matches(List.of(match))
                .build();

        when(getMatchByTeamNameUseCase.getMatchByTeamName(any())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/matches/getMatchByTeamName")
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                            "teamName": "Test Team",
                            "page": 0,
                            "size": 5
                        }
                    """))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
                    {
                        "matches": [{
                            "id": 1,
                            "homeTeam": {
                                "id": 1,
                                "name": "Test Team",
                                "abbreviation": "TT",
                                "logoURL": "logo.test.com",
                                "yearFormed": 2000,
                                "stadium": {
                                    "id": 1,
                                    "name": "Test Stadium",
                                    "location": "Test Location",
                                    "capacity": 10000
                                }
                            },
                            "awayTeam": {
                                "id": 1,
                                "name": "Test Team",
                                "abbreviation": "TT",
                                "logoURL": "logo.test.com",
                                "yearFormed": 2000,
                                "stadium": {
                                    "id": 1,
                                    "name": "Test Stadium",
                                    "location": "Test Location",
                                    "capacity": 10000
                                }
                            },
                            "stadium": {
                                "id": 1,
                                "name": "Test Stadium",
                                "location": "Test Location",
                                "capacity": 10000
                            },
                            "dateAndTime": "2025-07-01T15:30:00"
                        }]
                    }
                    """));
        verify(getMatchByTeamNameUseCase).getMatchByTeamName(any());
    }

    @Test
    void getMatchByLeagueId() throws Exception {
        // Arrange
        Stadium stadium = Stadium.builder()
                .id(1L)
                .name("League Stadium")
                .location("League Location")
                .capacity(50000)
                .build();

        Team team1 = Team.builder()
                .id(1L)
                .name("Team A")
                .abbreviation("TA")
                .logoURL("logo.team.a")
                .yearFormed(1990)
                .stadium(stadium)
                .build();

        Team team2 = Team.builder()
                .id(2L)
                .name("Team B")
                .abbreviation("TB")
                .logoURL("logo.team.b")
                .yearFormed(1995)
                .stadium(stadium)
                .build();

        Match match = Match.builder()
                .id(1L)
                .homeTeam(team1)
                .awayTeam(team2)
                .stadium(stadium)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        GetMatchesByLeagueIdResponse response = GetMatchesByLeagueIdResponse.builder()
                .matches(List.of(match))
                .build();

        when(getMatchesByLeagueIdUseCase.getMatchesByLeagueId(any())).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/matches/byLeague/1?page=0&size=5"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
                {
                    "matches": [{
                        "id": 1,
                        "homeTeam": {
                            "id": 1,
                            "name": "Team A",
                            "abbreviation": "TA",
                            "logoURL": "logo.team.a",
                            "yearFormed": 1990,
                            "stadium": {
                                "id": 1,
                                "name": "League Stadium",
                                "location": "League Location",
                                "capacity": 50000
                            }
                        },
                        "awayTeam": {
                            "id": 2,
                            "name": "Team B",
                            "abbreviation": "TB",
                            "logoURL": "logo.team.b",
                            "yearFormed": 1995,
                            "stadium": {
                                "id": 1,
                                "name": "League Stadium",
                                "location": "League Location",
                                "capacity": 50000
                            }
                        },
                        "stadium": {
                            "id": 1,
                            "name": "League Stadium",
                            "location": "League Location",
                            "capacity": 50000
                        },
                        "dateAndTime": "2025-07-01T15:30:00"
                    }]
                }
                """));

        verify(getMatchesByLeagueIdUseCase).getMatchesByLeagueId(any());
    }

    @Test
    void getFiveLastMatchesAdded() throws Exception {
        // Arrange
        Stadium stadium = Stadium.builder()
                .id(1L)
                .name("Recent Stadium")
                .location("Recent City")
                .capacity(25000)
                .build();

        Team team1 = Team.builder()
                .id(1L)
                .name("Recent Team A")
                .abbreviation("RTA")
                .logoURL("logo.recent.a")
                .yearFormed(2010)
                .stadium(stadium)
                .build();

        Team team2 = Team.builder()
                .id(2L)
                .name("Recent Team B")
                .abbreviation("RTB")
                .logoURL("logo.recent.b")
                .yearFormed(2012)
                .stadium(stadium)
                .build();

        Match match1 = Match.builder()
                .id(1L)
                .homeTeam(team1)
                .awayTeam(team2)
                .stadium(stadium)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        Match match2 = Match.builder()
                .id(2L)
                .homeTeam(team2)
                .awayTeam(team1)
                .stadium(stadium)
                .dateAndTime(LocalDateTime.of(2025, 7, 1, 15, 30))
                .build();

        GetFiveLastMatchesResponse response = GetFiveLastMatchesResponse.builder()
                .matches(List.of(match1, match2))
                .build();

        when(getFiveLastAddedMatchesUseCase.getFiveLastMatches()).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/matches/fiveLatestAddedMatches"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
                {
                    "matches": [
                        {
                            "id": 1,
                            "homeTeam": {
                                "id": 1,
                                "name": "Recent Team A",
                                "abbreviation": "RTA",
                                "logoURL": "logo.recent.a",
                                "yearFormed": 2010,
                                "stadium": {
                                    "id": 1,
                                    "name": "Recent Stadium",
                                    "location": "Recent City",
                                    "capacity": 25000
                                }
                            },
                            "awayTeam": {
                                "id": 2,
                                "name": "Recent Team B",
                                "abbreviation": "RTB",
                                "logoURL": "logo.recent.b",
                                "yearFormed": 2012,
                                "stadium": {
                                    "id": 1,
                                    "name": "Recent Stadium",
                                    "location": "Recent City",
                                    "capacity": 25000
                                }
                            },
                            "stadium": {
                                "id": 1,
                                "name": "Recent Stadium",
                                "location": "Recent City",
                                "capacity": 25000
                            },
                            "dateAndTime": "2025-07-01T15:30:00"
                        },
                        {
                            "id": 2,
                            "homeTeam": {
                                "id": 2,
                                "name": "Recent Team B",
                                "abbreviation": "RTB",
                                "logoURL": "logo.recent.b",
                                "yearFormed": 2012,
                                "stadium": {
                                    "id": 1,
                                    "name": "Recent Stadium",
                                    "location": "Recent City",
                                    "capacity": 25000
                                }
                            },
                            "awayTeam": {
                                "id": 1,
                                "name": "Recent Team A",
                                "abbreviation": "RTA",
                                "logoURL": "logo.recent.a",
                                "yearFormed": 2010,
                                "stadium": {
                                    "id": 1,
                                    "name": "Recent Stadium",
                                    "location": "Recent City",
                                    "capacity": 25000
                                }
                            },
                            "stadium": {
                                "id": 1,
                                "name": "Recent Stadium",
                                "location": "Recent City",
                                "capacity": 25000
                            },
                            "dateAndTime": "2025-07-01T15:30:00"
                        }
                    ]
                }
            """));

        verify(getFiveLastAddedMatchesUseCase).getFiveLastMatches();
    }
}