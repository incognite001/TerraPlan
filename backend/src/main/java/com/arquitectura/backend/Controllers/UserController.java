package com.arquitectura.backend.Controllers;

import org.springframework.web.bind.annotation.*;
import com.arquitectura.backend.Entities.User;
import com.arquitectura.backend.Services.UserService;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> listar(){
        return service.listar();
    }
    @PostMapping
    public User guardar(@RequestBody User red){
        return service.guardar(red);
    }
    @GetMapping("/{id}")
    public User buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public User actualizar(@PathVariable Long id, @RequestBody User red){
        red.setId(id);
        return service.guardar(red);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @PostMapping("/login")
    public ResponseEntity<?> validarLogin(@RequestBody User loginUser) {
        Optional<User> usuarioValido = service.login(loginUser.getCorreo(), loginUser.getPassword());
        if (usuarioValido.isPresent()) {
            return ResponseEntity.ok(usuarioValido.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Correo o contraseña incorrectos");
        }
    }
}
