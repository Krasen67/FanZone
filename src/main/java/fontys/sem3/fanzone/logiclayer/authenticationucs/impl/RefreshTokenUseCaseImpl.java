package fontys.sem3.fanzone.logiclayer.authenticationucs.impl;

import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenResponseDTO;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RefreshTokenUseCase;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RefreshTokenUseCaseImpl implements RefreshTokenUseCase {
    private JwtTokenService jwtTokenService;


    @Override
    public RefreshTokenResponseDTO getRefreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO) {
        // 1. Validate refresh token
        if (!jwtTokenService.validateToken(refreshTokenRequestDTO.getRefreshToken()) || jwtTokenService.isTokenExpired(refreshTokenRequestDTO.getRefreshToken())) {
            throw new RuntimeException("Invalid or expired refresh token");
        }

        // 2. Extract userId and role
        Long userId = jwtTokenService.extractUserId(refreshTokenRequestDTO.getRefreshToken());
        String role = jwtTokenService.extractRole(refreshTokenRequestDTO.getRefreshToken());

        // 3. Generate new access token
        String newAccessToken = jwtTokenService.generateAccessToken(userId, role);

        return RefreshTokenResponseDTO.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshTokenRequestDTO.getRefreshToken()) // reuse old refresh token
                .role(role)
                .build();
    }
}
