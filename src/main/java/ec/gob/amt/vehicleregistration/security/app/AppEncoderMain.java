package ec.gob.amt.vehicleregistration.security.app;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class AppEncoderMain {

	public static void main(String[] args) {

		System.out.println(new BCryptPasswordEncoder().encode("asdf"));
	}
}