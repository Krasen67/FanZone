package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.authenticationdto.*;

import fontys.sem3.fanzone.logiclayer.authenticationucs.ChangePasswordUseCase;
import fontys.sem3.fanzone.logiclayer.authenticationucs.LoginUseCase;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RefreshTokenUseCase;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RegisterUseCase;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("auth")
@AllArgsConstructor
public class AuthenticationController {
    private RegisterUseCase registerUseCase;
    private LoginUseCase loginUseCase;
    private RefreshTokenUseCase refreshTokenUseCase;
    private ChangePasswordUseCase changePasswordUseCase;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@RequestBody @Valid RegisterRequest requestDTO) {
        RegisterResponse registerResponse = registerUseCase.registerUser(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody @Valid LoginRequestDTO requestDTO) {
        LoginResponse loginResponse = loginUseCase.loginUser(requestDTO);
        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse> refreshToken(@RequestBody @Valid RefreshTokenRequest request) {
        System.out.println("Refresh endpoint hit with token: " + request.getRefreshToken());
        RefreshTokenResponse response = refreshTokenUseCase.getRefreshToken(request);
        System.out.println("Generated new access token: " + response.getAccessToken());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/changePassword")
    public ResponseEntity<ChangePasswordResponse> changePassword(@RequestBody @Valid ChangePasswordRequest request) {
        ChangePasswordResponse response = changePasswordUseCase.changePassword(request);
        return ResponseEntity.ok(response);
    }

}
