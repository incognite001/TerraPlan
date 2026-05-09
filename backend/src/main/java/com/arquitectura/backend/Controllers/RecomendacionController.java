package com.arquitectura.backend.Controllers;

import org.springframework.web.bind.annotation.*;
import com.arquitectura.backend.Entities.Recomendacion;
import com.arquitectura.backend.Services.RecomendacionService;
import java.util.List;

@RestController
@RequestMapping("/recomendaciones")
public class RecomendacionController {

    private final RecomendacionService service;

    public RecomendacionController(RecomendacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Recomendacion> listar(){
        return service.listar();
    }
    @PostMapping
    public Recomendacion guardar(@RequestBody Recomendacion red){
        return service.guardar(red);
    }
    @GetMapping("/{id}")
    public Recomendacion buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Recomendacion actualizar(@PathVariable Long id, @RequestBody Recomendacion red){
        red.setId(id);
        return service.guardar(red);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

}
