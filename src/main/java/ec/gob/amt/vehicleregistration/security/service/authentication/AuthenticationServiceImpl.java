package ec.gob.amt.vehicleregistration.security.service.authentication;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import ec.gob.amt.vehicleregistration.model.AuthRequest;
import ec.gob.amt.vehicleregistration.model.AuthResponse;
import ec.gob.amt.vehicleregistration.security.service.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static java.util.Objects.isNull;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserDetailsService userDetailsService;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse login(AuthRequest authRequest) {

        log.info("authRequest {}", authRequest);

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));

        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUserName());

        log.info("userDetails {}", userDetails);

        if (isNull(userDetails)) {
            throw new IllegalArgumentException("Invalid user or password.");
        }

        String token = jwtService.generateToken(userDetails);

        // registrar sesion exitosa

        return new AuthResponse().token(token);
    }
}