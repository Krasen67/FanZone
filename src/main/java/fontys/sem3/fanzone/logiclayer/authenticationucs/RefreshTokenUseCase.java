package fontys.sem3.fanzone.logiclayer.authenticationucs;

import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenRequest;
import fontys.sem3.fanzone.domain.authenticationdto.RefreshTokenResponse;

public interface RefreshTokenUseCase {
   RefreshTokenResponse getRefreshToken(RefreshTokenRequest refreshTokenRequest);
}
