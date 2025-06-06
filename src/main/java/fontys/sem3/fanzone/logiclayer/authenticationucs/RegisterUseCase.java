package fontys.sem3.fanzone.logiclayer.authenticationucs;

import fontys.sem3.fanzone.domain.authenticationdto.RegisterRequest;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterResponse;

public interface RegisterUseCase {
    RegisterResponse registerUser(RegisterRequest registerRequest);
}
