package forohub.forohub.service;

import forohub.forohub.configuration.security.JwtUtils;
import forohub.forohub.dto.AuthResponse;
import forohub.forohub.dto.LoginRequest;
import forohub.forohub.model.User;
import forohub.forohub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public AuthResponse login(LoginRequest request) {
        System.out.println("Entró al servicio");

        var validateUser = this.userRepository.findByEmail(request.getEmail());
        if (validateUser.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found");
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtils.generateAccessToken(userDetails);
            return new AuthResponse(token, "Bearer");

        } catch (BadCredentialsException ex) {
            // contraseña incorrecta
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        } catch (AuthenticationException ex) {
            // otros problemas de autenticación
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No se pudo autenticar: " + ex.getMessage());
        }
    }

}
