package fontys.sem3.fanzone.logiclayer.authenticationucs;

import fontys.sem3.fanzone.domain.authenticationdto.LoginRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.LoginResponse;

public interface LoginUseCase {
    LoginResponse loginUser(LoginRequestDTO loginRequestDTO);
}
