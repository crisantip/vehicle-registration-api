package ec.gob.amt.vehicleregistration.security.service.authentication;

import ec.gob.amt.vehicleregistration.model.AuthRequest;
import ec.gob.amt.vehicleregistration.model.AuthResponse;

public interface AuthenticationService {

    AuthResponse login(AuthRequest AuthRequest);
}