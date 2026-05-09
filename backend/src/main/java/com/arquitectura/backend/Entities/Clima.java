package com.arquitectura.backend.Entities;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "clima") @Data @NoArgsConstructor @AllArgsConstructor
public class Clima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double temperatura;
    private Double humedad;
    private Double viento;
    private String estado;
    private LocalDateTime fechaConsulta;

    @ManyToOne
    @JoinColumn(name = "id_ubicacion")
    @JsonIgnore
    private Ubicacion ubicacion;
}
