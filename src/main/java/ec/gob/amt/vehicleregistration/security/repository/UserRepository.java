package ec.gob.amt.vehicleregistration.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ec.gob.amt.vehicleregistration.security.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByUserNameIgnoreCase(String user);
}