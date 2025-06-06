package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenRequest;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenResponse;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RefreshTokenUseCase;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RefreshTokenUseCaseImpl implements RefreshTokenUseCase {
    private JwtTokenService jwtTokenService;


    @Override
    public RefreshTokenResponse getRefreshToken(RefreshTokenRequest refreshTokenRequest) {
        // 1. Validate refresh token
        if (!jwtTokenService.validateToken(refreshTokenRequest.getRefreshToken()) || jwtTokenService.isTokenExpired(refreshTokenRequest.getRefreshToken())) {
            throw new RuntimeException("Invalid or expired refresh token");
        }

        // 2. Extract userId and role
        Long userId = jwtTokenService.extractUserId(refreshTokenRequest.getRefreshToken());
        String role = jwtTokenService.extractRole(refreshTokenRequest.getRefreshToken());

        // 3. Generate new access token
        String newAccessToken = jwtTokenService.generateAccessToken(userId, role);

        return RefreshTokenResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshTokenRequest.getRefreshToken()) // reuse old refresh token
                .role(role)
                .build();
    }
}
