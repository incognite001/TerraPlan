package com.arquitectura.backend.Services;

import com.arquitectura.backend.Entities.User;
import com.arquitectura.backend.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService extends GenericService<User, Long> {//NOS AYUDA CON NO ESCRIBIR EL CODIGO REPETITIVO EN TODAS LAS ENTIDADES

    public UserService(UserRepository repository) {
        super(repository);
    }
}
