package com.example.academia_jedi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class Maestro {
    private UUID id;
    @Schema(example = "Obi-Wan Kenobi")
    private String nombre;
    @Schema(example = "COMBATE")
    private Especialidad especialidad;
    @Builder.Default //Para que asigne por defecto el ArrayList cuando usemos builder
    private List<UUID> padawanIds = new ArrayList<>();
}
