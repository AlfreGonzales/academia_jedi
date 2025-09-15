package com.example.academia_jedi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReporteResponse {
    @Schema(example = "50")
    int totalMaestros;
    @Schema(example = "5")
    int totalPadawans;
    @Schema(example = "10")
    double promPadawansPorMaestro;
}
