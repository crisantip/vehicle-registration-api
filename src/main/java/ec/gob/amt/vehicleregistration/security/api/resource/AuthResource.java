package ec.gob.amt.vehicleregistration.security.api.resource;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ec.gob.amt.vehicleregistration.api.AuthApi;
import ec.gob.amt.vehicleregistration.model.AuthRequest;
import ec.gob.amt.vehicleregistration.model.AuthResponse;
import ec.gob.amt.vehicleregistration.security.service.authentication.AuthenticationService;

@Slf4j
@RestController
@AllArgsConstructor
public class AuthResource implements AuthApi {

    private final AuthenticationService authService;

    @Override
    public ResponseEntity<AuthResponse> authLogin(AuthRequest authRequest) {
        log.info("login ...");
        var authResponse = authService.login(authRequest);
        return ResponseEntity.ok().body(authResponse);
    }
}