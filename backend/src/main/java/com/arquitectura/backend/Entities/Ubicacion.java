package com.arquitectura.backend.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity @Table(name = "ubicacion") @Data @NoArgsConstructor @AllArgsConstructor
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double latitud;
    private Double longitud;
    private String ciudad;
    private String pais;

    @OneToMany(mappedBy = "ubicacion")
    private List<Clima> climas;
    @OneToOne(mappedBy = "ubicacion")
    private Suelo suelo;
    @OneToOne(mappedBy = "ubicacion")
    private AnalisisSolar analisisSolar;
    @OneToMany(mappedBy = "ubicacion")
    private List<RiesgoNatural> riesgos;
}
