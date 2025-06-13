package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.domainclasses.League;
import fontys.sem3.fanzone.domain.leaguedto.GetAllLeaguesResponse;
import fontys.sem3.fanzone.logiclayer.leagueucs.GetLeagueUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;




import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;



@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class LeagueControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtTokenService jwtTokenService;

    @MockBean
    private GetLeagueUseCase getLeagueUseCaseMock;

        @Test
        void getMatches_shouldReturn200WithLeaguesArray() throws Exception {
            // Arrange
            GetAllLeaguesResponse response = GetAllLeaguesResponse.builder()
                    .leagues(List.of(
                            League.builder()
                                    .id(1L)
                                    .name("La Liga")
                                    .build(),
                            League.builder()
                                    .id(2L)
                                    .name("Premier League")
                                    .build()
                    ))
                    .build();

            when(getLeagueUseCaseMock.getAllLeagues()).thenReturn(response);

            String token = jwtTokenService.generateAccessToken(1L, "CUSTOMER");


            // Act & Assert
            mockMvc.perform(get("/leagues")
                    .header("Authorization", "Bearer " + token)
                    .contentType(APPLICATION_JSON_VALUE))
                    .andDo(print())
                    .andExpect(status().isOk())
                    .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                    .andExpect(content().json("""
                {
                    "leagues": [
                        {"id": 1,"name": "La Liga"},
                        {"id": 2, "name": "Premier League"}
                    ]
                }
            """));

            // Verify
            verify(getLeagueUseCaseMock).getAllLeagues();
        }
    }
