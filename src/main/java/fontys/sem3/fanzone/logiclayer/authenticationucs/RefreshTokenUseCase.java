package fontys.sem3.fanzone.logiclayer.authenticationucs;

import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenResponseDTO;

public interface RefreshTokenUseCase {
   RefreshTokenResponseDTO getRefreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO);
}
