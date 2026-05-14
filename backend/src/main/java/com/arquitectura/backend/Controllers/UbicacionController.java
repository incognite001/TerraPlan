package com.arquitectura.backend.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Services.UbicacionService;
import java.util.List;


@RestController
@RequestMapping("/ubicaciones")
@CrossOrigin(origins = "*")
public class UbicacionController {

    private final UbicacionService service;

    public UbicacionController(UbicacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ubicacion> listar(){
        return service.listar();
    }
    @PostMapping
    public Ubicacion guardar(@RequestBody Ubicacion red){
        return service.guardar(red);
    }
    @GetMapping("/{id}")
    public Ubicacion buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Ubicacion actualizar(@PathVariable Long id, @RequestBody Ubicacion red){
        red.setId(id);
        return service.guardar(red);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Ubicacion>> listarPorUsuario(@PathVariable Long usuarioId) {

        List<Ubicacion> misUbicaciones = service.listarPorUsuario(usuarioId);

        return ResponseEntity.ok(misUbicaciones);
    }
    @PostMapping("/guardarpais")
    public Ubicacion guardar1(
            @RequestBody Ubicacion ubi
    ) throws Exception {

        return service.guardarpais(ubi);
    }

}
