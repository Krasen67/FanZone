package fontys.sem3.fanzone.logiclayer.authenticationucs;

import fontys.sem3.fanzone.domain.authenticationdto.LoginRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.LoginResponseDTO;

public interface LoginUseCase {
    LoginResponseDTO loginUser(LoginRequestDTO loginRequestDTO);
}
