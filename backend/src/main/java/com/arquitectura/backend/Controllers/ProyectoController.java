package com.arquitectura.backend.Controllers;

import org.springframework.web.bind.annotation.*;
import com.arquitectura.backend.Entities.Proyecto;
import com.arquitectura.backend.Services.ProyectoService;
import java.util.List;

@RestController
@RequestMapping("/proyectos")
public class ProyectoController {

    private final ProyectoService service;

    public ProyectoController(ProyectoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Proyecto> listar(){
        return service.listar();
    }
    @PostMapping
    public Proyecto guardar(@RequestBody Proyecto red){
        return service.guardar(red);
    }
    @GetMapping("/{id}")
    public Proyecto buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Proyecto actualizar(@PathVariable Long id, @RequestBody Proyecto red){
        red.setId(id);
        return service.guardar(red);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

}
