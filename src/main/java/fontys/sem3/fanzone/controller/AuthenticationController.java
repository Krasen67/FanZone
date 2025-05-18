package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.authenticationdto.*;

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

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDTO> registerUser(@RequestBody @Valid RegisterRequestDTO requestDTO) {
        RegisterResponseDTO registerResponseDTO = registerUseCase.registerUser(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerResponseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginUser(@RequestBody @Valid LoginRequestDTO requestDTO) {
        LoginResponseDTO loginResponseDTO = loginUseCase.loginUser(requestDTO);
        return ResponseEntity.ok(loginResponseDTO);
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponseDTO> refreshToken(@RequestBody @Valid RefreshTokenRequestDTO request) {
        RefreshTokenResponseDTO response = refreshTokenUseCase.getRefreshToken(request);
        System.out.println("🔁 Refresh endpoint called for userId: ");
        return ResponseEntity.ok(response);
    }
}
