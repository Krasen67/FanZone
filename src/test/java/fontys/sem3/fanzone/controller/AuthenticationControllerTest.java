package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.authenticationdto.LoginRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.LoginResponse;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterRequest;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterResponse;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.logiclayer.authenticationucs.LoginUseCase;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RegisterUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;



import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;


@ExtendWith(MockitoExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {"JWT_SECRET=your-test-secret-key-1234567890"})
class AuthenticationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RegisterUseCase registerUseCase;

    @MockBean
    private LoginUseCase loginUseCase;

    @Test
    void registerUseCase() throws Exception {

        // Arrange
        RegisterRequest request = RegisterRequest.builder()
                .username("username")
                .password("password")
                .role(UserRole.CUSTOMER)
                .build();

        RegisterResponse response= RegisterResponse.builder()
                .id(1L)
                .build();

        when(registerUseCase.registerUser(request)).thenReturn(response);

        mockMvc.perform(post("/auth/register")
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "username": "username",
                          "password": "password",
                          "role": "CUSTOMER"
                        }
                    """))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "id": 1
                }
            """));

        // Verify
        verify(registerUseCase).registerUser(request);
        verifyNoInteractions(loginUseCase);
    }

    @Test
    void loginUseCase() throws Exception {

        // Arrange
        LoginRequestDTO request = LoginRequestDTO.builder()
                .username("username")
                .password("password")
                .build();

        LoginResponse response= LoginResponse.builder()
                .accessToken("token")
                .userId(1L)
                .refreshToken("refresh token")
                .role("ADMIN")
                .build();


        when(loginUseCase.loginUser(request)).thenReturn(response);

        mockMvc.perform(post("/auth/login")
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "username": "username",
                          "password": "password"
                        }
                    """))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(content().json("""
                {
                  "accessToken": "token",
                  "userId": 1,
                  "refreshToken": "refresh token",
                  "role": "ADMIN"
                }
            """));

        // Verify
        verify(loginUseCase).loginUser(request);
        verifyNoInteractions(registerUseCase);
    }

}