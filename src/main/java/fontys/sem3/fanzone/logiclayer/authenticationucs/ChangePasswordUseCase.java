package fontys.sem3.fanzone.logiclayer.authenticationucs;

import fontys.sem3.fanzone.domain.authenticationdto.ChangePasswordRequest;
import fontys.sem3.fanzone.domain.authenticationdto.ChangePasswordResponse;

public interface ChangePasswordUseCase {
    ChangePasswordResponse changePassword(ChangePasswordRequest changePasswordRequest);
}
