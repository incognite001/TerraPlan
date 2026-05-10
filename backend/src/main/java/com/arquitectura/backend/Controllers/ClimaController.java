package com.arquitectura.backend.Controllers;

import com.arquitectura.backend.Dtos.ClimaDto;
import com.arquitectura.backend.Dtos.PromedioClimaDto;
import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Services.UbicacionService;
import org.springframework.web.bind.annotation.*;
import com.arquitectura.backend.Entities.Clima;
import com.arquitectura.backend.Services.ClimaService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/climas")
public class ClimaController {

    private final ClimaService climaservice;
    private final UbicacionService ubicacionservice;

    public ClimaController(ClimaService climaservice,UbicacionService ubicacionservice) {
        this.climaservice = climaservice;
        this.ubicacionservice=ubicacionservice;
    }

    @GetMapping
    public List<Clima> listar(){
        return climaservice.listar();
    }
    @PostMapping
    public Clima guardar(@RequestBody Clima red){
        return climaservice.guardar(red);
    }
    @GetMapping("/{id}")
    public Clima buscar(@PathVariable Long id){
        return climaservice.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Clima actualizar(@PathVariable Long id, @RequestBody Clima red){
        red.setId(id);
        return climaservice.guardar(red);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        climaservice.eliminar(id);
    }

    @GetMapping("/ubicacion/{id}")//consulta usando lat y long
    public ClimaDto obtenerClima(
            @PathVariable Long id)
            throws Exception {

        Ubicacion ubicacion =
                ubicacionservice.buscarPorId(id);

        return climaservice.obtenerClima(
                ubicacion
        );
    }
    @GetMapping("/promedios/{ubicacionId}/{inicio}/{fin}")//promedios de temperatura, viento, humedad
    public PromedioClimaDto promedioClimaDto(
            @PathVariable Long ubicacionId,
            @PathVariable String inicio,
            @PathVariable String fin){

        return climaservice.promedioClimaDto(
                ubicacionId,
                LocalDateTime.parse(inicio),
                LocalDateTime.parse(fin)
        );
    }
}
