package com.arquitectura.backend.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name = "suelo") @Data @NoArgsConstructor @AllArgsConstructor
public class Suelo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tipo;
    private String resistencia;

    @OneToOne
    @JoinColumn(name = "id_ubicacion")
    @JsonIgnore
    private Ubicacion ubicacion;
}
