package com.example.academia_jedi.controllers;

import com.example.academia_jedi.dto.PadawanDto;
import com.example.academia_jedi.entities.Padawan;
import com.example.academia_jedi.entities.Rango;
import com.example.academia_jedi.services.PadawanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/padawans")
public class PadawanController {
    private final PadawanService service;

    public PadawanController(PadawanService service) {
        this.service = service;
    }

    @GetMapping()
    @Operation(summary = "Obtener todos los padawans", description = "Devuelve todos los padawans registrados en la academia")
    @ApiResponse(responseCode = "200", description = "Lista obtenida con exito")
    public ResponseEntity<List<Padawan>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un padawan", description = "Devuelve un padawans registrado en la academia")
    @ApiResponse(responseCode = "200", description = "Padawan obtenido con exito")
    @ApiResponse(responseCode = "404", description = "Padawan no encontrado")
    public ResponseEntity<Padawan> findById(
            @Parameter(description = "id del padawan", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping()
    @Operation(summary = "Crear un padawan", description = "Registra un padawan en la academia")
    @ApiResponse(responseCode = "201", description = "Padawan creado con exito")
    @ApiResponse(responseCode = "400", description = "Error en los datos del padawan")
    public ResponseEntity<Padawan> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del padawan en formato JSON",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "Ejemplo padawan",
                                        summary = "Objeto de padawan",
                                        value = "{\"nombre\": \"Ahsoka Tano\", \"rango\": \"Iniciado\", \"nivel\": 1}")
                            }
                    )
            )
            @RequestBody PadawanDto padawan
    ) {
        Padawan p = service.create(padawan);
        return ResponseEntity.created(URI.create("/padwans/" + p.getId())).body(p);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un padawan", description = "Modifica los datos de un padawan")
    @ApiResponse(responseCode = "200", description = "Padawan actualizado con exito")
    @ApiResponse(responseCode = "404", description = "Padawan no encontrado")
    public ResponseEntity<Padawan> update(
            @Parameter(description = "id del padawan", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del padawan en formato JSON",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "Ejemplo padawan",
                                            summary = "Objeto de padawan",
                                            value = "{\"nombre\": \"Ahsoka Tano\", \"rango\": \"Iniciado\", \"nivel\": 1}")
                            }
                    )
            )
            @RequestBody() PadawanDto padawan) {
        return ResponseEntity.ok(service.update(id, padawan));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Actualizar un campo de padawan", description = "Modifica un campo de padawan")
    @ApiResponse(responseCode = "200", description = "Padawan actualizado con exito")
    @ApiResponse(responseCode = "400", description = "El campo no existe")
    @ApiResponse(responseCode = "404", description = "Padawan no encontrado")
    public ResponseEntity<Padawan> patch(
            @Parameter(description = "id del padawan", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del padawan en formato JSON",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "Ejemplo padawan",
                                            summary = "Objeto de padawan",
                                            value = "{\"nombre\": \"Ahsoka Tano\"}")
                            }
                    )
            )
            @RequestBody() PadawanDto padawan) {
        return ResponseEntity.ok(service.patch(id, padawan));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Borrar un padawan", description = "Elimina los datos de un padawan")
    @ApiResponse(responseCode = "204", description = "Padawan eliminado con exito")
    @ApiResponse(responseCode = "404", description = "Padawan no encontrado")
    public ResponseEntity<Void> delete(
            @Parameter(description = "id del padawan", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id
    ) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar/{rango}")
    @Operation(summary = "Filtrar padawans", description = "Filtra padawans de acuerdo a su rango")
    @ApiResponse(responseCode = "200", description = "Lista de padawans devuelta con exito")
    @ApiResponse(responseCode = "400", description = "El rango no existe")
    public ResponseEntity<List<Padawan>> filtrarPorRango(@PathVariable Rango rango) {
        return ResponseEntity.ok(service.filtrarPorRango(rango.name()));
    }
}
