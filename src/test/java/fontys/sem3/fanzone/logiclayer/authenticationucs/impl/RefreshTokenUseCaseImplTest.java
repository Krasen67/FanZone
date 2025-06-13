package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenRequest;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenResponse;
import fontys.sem3.fanzone.domain.domainclasses.UserRole;
import fontys.sem3.fanzone.exceptions.authenticationex.InvalidCredentialsException;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RefreshTokenUseCase;
import fontys.sem3.fanzone.repository.entities.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RefreshTokenUseCaseImplTest {

    @Mock
    private JwtTokenService jwtTokenService;

    @InjectMocks
    private RefreshTokenUseCaseImpl refreshTokenUseCase;


    @Test
    void testGetRefreshToken() {
        RefreshTokenRequest request = RefreshTokenRequest.builder()
                .refreshToken("refreshToken")
                .build();

        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .role(UserRole.CUSTOMER)
                .build();

        RefreshTokenResponse expectedResponse = RefreshTokenResponse.builder()
                .refreshToken("refreshToken")
                .accessToken("accessToken")
                .role("CUSTOMER")
                .build();

        when(jwtTokenService.validateToken(any(String.class))).thenReturn(true);
        when(jwtTokenService.isTokenExpired(any(String.class))).thenReturn(false);
        when(jwtTokenService.extractUserId(any(String.class))).thenReturn(1L);
        when(jwtTokenService.extractRole(any(String.class))).thenReturn(UserRole.CUSTOMER.toString());
        when(jwtTokenService.generateAccessToken(eq(1L), eq(UserRole.CUSTOMER.toString()))).thenReturn("accessToken");


        RefreshTokenResponse actualResponse = refreshTokenUseCase.getRefreshToken(request);

        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);
        verify(jwtTokenService).validateToken(eq(request.getRefreshToken()));
        verify(jwtTokenService).isTokenExpired(eq(request.getRefreshToken()));
        verify(jwtTokenService).extractUserId(eq(request.getRefreshToken()));
        verify(jwtTokenService).extractRole(eq(request.getRefreshToken()));
        verify(jwtTokenService).generateAccessToken(eq(1L), eq("CUSTOMER"));
    }

    @Test
    void testGetRefreshToken_InvalidException() {
        RefreshTokenRequest request = RefreshTokenRequest.builder()
                .refreshToken("refreshToken")
                .build();

        RefreshTokenResponse expectedResponse = RefreshTokenResponse.builder()
                .refreshToken("refreshToken")
                .accessToken("accessToken")
                .role("CUSTOMER")
                .build();

        when(jwtTokenService.validateToken(any(String.class))).thenReturn(true);
        when(jwtTokenService.isTokenExpired(any(String.class))).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            refreshTokenUseCase.getRefreshToken(request);
        });


        verify(jwtTokenService).validateToken(eq(request.getRefreshToken()));
    }
    @Test
    void testGetRefreshToken_ExpiredToken() {
        RefreshTokenRequest request = RefreshTokenRequest.builder()
                .refreshToken("expiredToken")
                .build();

        when(jwtTokenService.validateToken(any(String.class))).thenReturn(true);
        when(jwtTokenService.isTokenExpired(any(String.class))).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            refreshTokenUseCase.getRefreshToken(request);
        });

        assertEquals("Invalid or expired refresh token", exception.getMessage());
        verify(jwtTokenService).validateToken(eq(request.getRefreshToken()));
        verify(jwtTokenService).isTokenExpired(eq(request.getRefreshToken()));
    }

}