package forohub.forohub.controller;

import forohub.forohub.dto.AuthResponse;
import forohub.forohub.dto.LoginRequest;
import forohub.forohub.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService; // inyección por constructor (lombok)


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login( @Valid @RequestBody LoginRequest loginRequest) {
        System.out.println("Entro al controlador");
        return ResponseEntity.ok(authService.login(loginRequest));
    }

}
