package com.example.academia_jedi.dto;

import com.example.academia_jedi.entities.Especialidad;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class MaestroDto {
    @Schema(example = "Obi-Wan Kenobi")
    private String nombre;

    @Schema(example = "Formación de jóvenes")
    private Especialidad especialidad;
}
