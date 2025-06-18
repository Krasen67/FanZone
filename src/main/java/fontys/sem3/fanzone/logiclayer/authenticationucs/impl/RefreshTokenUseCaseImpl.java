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
        // 1. Validate the incoming refresh token (this checks signature and expiration)
        if (!jwtTokenService.validateToken(refreshTokenRequest.getRefreshToken())) {
            throw new RuntimeException("Invalid refresh token");
        }

        // 2. Extract claims from the old refresh token
        Long userId = jwtTokenService.extractUserId(refreshTokenRequest.getRefreshToken());
        String role = jwtTokenService.extractRole(refreshTokenRequest.getRefreshToken());

        // 3. Generate new tokens (both access and refresh)
        String newAccessToken = jwtTokenService.generateAccessToken(userId, role);
        String newRefreshToken = jwtTokenService.generateRefreshToken(userId, role);

        return RefreshTokenResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken) // Send the new refresh token
                .role(role)
                .build();
    }
}
