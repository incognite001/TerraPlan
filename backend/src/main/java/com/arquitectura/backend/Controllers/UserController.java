package com.arquitectura.backend.Controllers;

import org.springframework.web.bind.annotation.*;
import com.arquitectura.backend.Entities.User;
import com.arquitectura.backend.Services.UserService;
import java.util.List;

@RestController
@RequestMapping("/users")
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

}
