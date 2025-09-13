package ec.gob.amt.vehicleregistration.security.service.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ec.gob.amt.vehicleregistration.security.entity.UserEntity;
import ec.gob.amt.vehicleregistration.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import static java.util.Objects.isNull;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity userEntity = userRepository.findByUserNameIgnoreCase(username);

        if (isNull(userEntity)) {
            throw new UsernameNotFoundException("El usuario " + username + " no existe");
        }

        List<SimpleGrantedAuthority> authorities = userEntity.getAuthorities().stream()
                .map(a -> new SimpleGrantedAuthority(a.getName())).toList();

        return User.builder()
                .username(userEntity.getUserName())
                .password(userEntity.getPassword())
                .authorities(authorities).build();
    }
}