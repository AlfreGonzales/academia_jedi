package com.example.academia_jedi.controllers;

import com.example.academia_jedi.entities.Padawan;
import com.example.academia_jedi.services.AsignacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
public class AsignacionController {
    private final AsignacionService service;

    public AsignacionController(AsignacionService service) {
        this.service = service;
    }

    @PostMapping("/maestros/{id}/padawans/{padawanId}")
    @Operation(summary = "Asginar un padawan", description = "Asgina un padawan a un maestro")
    @ApiResponse(responseCode = "201", description = "Se asigna el padawan correctamente")
    @ApiResponse(responseCode = "404", description = "No existe el maestro o el padawan")
    public ResponseEntity<Void> asignarPadawan(
            @Parameter(description = "id del maestro", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @Parameter(description = "id del padawan", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID padawanId) {
        service.asignarPadawan(id, padawanId);
        return ResponseEntity.created(URI.create("/maestros/" + id + "/padawans/" + padawanId)).build();
    }

    @GetMapping("/maestros/{id}/padawans")
    @Operation(summary = "Obtener padawas de maestro", description = "Devuelve todos los pawadas de un determinado maestro")
    @ApiResponse(responseCode = "200", description = "Lista de padawas obtenida con exito")
    @ApiResponse(responseCode = "404", description = "No existe el maestro")
    public ResponseEntity<List<Padawan>> padawansDeMaestro(
            @Parameter(description = "id del maestro", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(service.padawansDeMaestro(id));
    }
}
