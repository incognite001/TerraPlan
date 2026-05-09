package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.User;
public interface UserRepository extends JpaRepository<User, Long> {
}
