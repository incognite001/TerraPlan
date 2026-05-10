package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.User;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCorreoAndPassword(String correo, String password);
}
