package com.example.academia_jedi.controllers;

import com.example.academia_jedi.dto.ReporteResponse;
import com.example.academia_jedi.services.ReporteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReporteController {
    private final ReporteService service;

    public ReporteController(ReporteService service) {
        this.service = service;
    }

    @GetMapping("/academia/resumen")
    @Operation(summary = "Obtener reporte", description = "Devuelve reporte con datos de maestros y pawadans")
    @ApiResponse(responseCode = "200", description = "Reporte devuelto exitosamente")
    public ResponseEntity<ReporteResponse> reporte() {
        return ResponseEntity.ok(service.reporte());
    }
}
