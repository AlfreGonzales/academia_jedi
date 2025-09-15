package com.example.academia_jedi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class Padawan {
    private UUID id;
    @Schema(example = "Ahsoka Tano")
    private String nombre;
    @Schema(example = "INICIADO")
    private Rango rango;
    @Schema(example = "1")
    private int nivel;
}
