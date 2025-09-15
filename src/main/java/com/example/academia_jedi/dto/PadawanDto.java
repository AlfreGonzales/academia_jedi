package com.example.academia_jedi.dto;

import com.example.academia_jedi.entities.Rango;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class PadawanDto {
    @Schema(example = "Ahsoka Tano")
    private String nombre;

    @Schema(example = "Iniciado")
    private Rango rango;

    @Schema(example = "1")
    private Integer nivel;
}
