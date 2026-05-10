package com.arquitectura.backend.Services;

import com.arquitectura.backend.Entities.User;
import com.arquitectura.backend.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService extends GenericService<User, Long> {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        super(userRepository);
        this.userRepository = userRepository;
    }

    public Optional<User> login(String correo, String password) {
        return userRepository.findByCorreoAndPassword(correo, password);
    }
}
