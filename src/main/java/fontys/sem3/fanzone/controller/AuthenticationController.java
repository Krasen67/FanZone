package fontys.sem3.fanzone.controller;

import fontys.sem3.fanzone.domain.authenticationdto.LoginRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.LoginResponseDTO;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterRequestDTO;
import fontys.sem3.fanzone.domain.authenticationdto.RegisterResponseDTO;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketRequest;
import fontys.sem3.fanzone.domain.ticketdto.CreateTicketResponse;
import fontys.sem3.fanzone.logiclayer.authenticationucs.LoginUseCase;
import fontys.sem3.fanzone.logiclayer.authenticationucs.RegisterUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;
import javax.validation.Valid;

@RestController
@RequestMapping("auth")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthenticationController {
    private RegisterUseCase registerUseCase;
    private LoginUseCase loginUseCase;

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
}
