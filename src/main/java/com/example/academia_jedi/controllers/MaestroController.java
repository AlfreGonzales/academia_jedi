package com.example.academia_jedi.controllers;

import com.example.academia_jedi.dto.MaestroDto;
import com.example.academia_jedi.entities.Especialidad;
import com.example.academia_jedi.entities.Maestro;
import com.example.academia_jedi.services.MaestroService;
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
@RequestMapping("/maestros")
public class MaestroController {
    private final MaestroService service;

    public MaestroController(MaestroService service) {
        this.service = service;
    }

    @GetMapping()
    @Operation(summary = "Obtener todos los maestros", description = "Devuelve todos los maestros registrados en la academia")
    @ApiResponse(responseCode = "200", description = "Lista obtenida con exito")
    public ResponseEntity<List<Maestro>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un maestro", description = "Devuelve un maestro registrado en la academia")
    @ApiResponse(responseCode = "200", description = "Maestro obtenido con exito")
    @ApiResponse(responseCode = "404", description = "Maestro no encontrado")
    public ResponseEntity<Maestro> findById(
            @Parameter(description = "id del maestro", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping()
    @Operation(summary = "Crear un maestro", description = "Registra un maestro en la academia")
    @ApiResponse(responseCode = "201", description = "Maestro creado con exito")
    @ApiResponse(responseCode = "400", description = "Error en los datos del maestro")
    public ResponseEntity<Maestro> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del maestro en formato JSON",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "Ejemplo maestro",
                                            summary = "Objeto de maestro",
                                            value = "{\"nombre\": \"Obi-Wan Kenobi\", \"especialidad\": \"Formación de jóvenes\"}")
                            }
                    )
            )
            @RequestBody MaestroDto maestro
    ) {
        Maestro m = service.create(maestro);
        return ResponseEntity.created(URI.create("/maestros/" + m.getId())).body(m);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un maestro", description = "Modifica los datos de un maestro")
    @ApiResponse(responseCode = "200", description = "Maestro actualizado con exito")
    @ApiResponse(responseCode = "404", description = "Maestro no encontrado")
    public ResponseEntity<Maestro> update(
            @Parameter(description = "id del maestro", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @RequestBody MaestroDto maestro
    ) {
        return ResponseEntity.ok(service.update(id, maestro));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Actualizar un campo de maestro", description = "Modifica un campo de un maestro")
    @ApiResponse(responseCode = "200", description = "Maestro actualizado con exito")
    @ApiResponse(responseCode = "400", description = "El campo no existe")
    @ApiResponse(responseCode = "404", description = "Maestro no encontrado")
    public ResponseEntity<Maestro> patch(
            @Parameter(description = "id del maestro", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del maestro en formato JSON",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(name = "Ejemplo maestro",
                                            summary = "Objeto de maestro",
                                            value = "{\"nombre\": \"Obi-Wan Kenobi\"}")
                            }
                    )
            )
            @RequestBody() MaestroDto maestro) {
        return ResponseEntity.ok(service.patch(id, maestro));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Borrar un maestro", description = "Elimina los datos de un maestro")
    @ApiResponse(responseCode = "204", description = "Maestro eliminado con exito")
    @ApiResponse(responseCode = "404", description = "Maestro no encontrado")
    public ResponseEntity<Void> delete(
            @Parameter(description = "id del maestro", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id
    ) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar/{especialidad}")
    @Operation(summary = "Filtrar maestros", description = "Filtra maestros de acuerdo a su especilidad")
    @ApiResponse(responseCode = "200", description = "Lista de maestros devuelta con exito")
    @ApiResponse(responseCode = "400", description = "La especialidad no existe")
    public ResponseEntity<List<Maestro>> filtrarPorEspecialidad(@PathVariable Especialidad especialidad) {
        return ResponseEntity.ok(service.filtrarPorEspecialidad(especialidad.name()));
    }
}
