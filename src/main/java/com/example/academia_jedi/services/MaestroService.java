package com.example.academia_jedi.services;

import com.example.academia_jedi.dto.MaestroDto;
import com.example.academia_jedi.entities.Especialidad;
import com.example.academia_jedi.entities.Maestro;
import com.example.academia_jedi.exceptions.BadRequestException;
import com.example.academia_jedi.exceptions.NotFoundException;
import com.example.academia_jedi.repositories.MaestroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MaestroService {
    private final MaestroRepository repo;

    public MaestroService(MaestroRepository repo) {
        this.repo = repo;
    }

    public List<Maestro> findAll() {
        return repo.findAll();
    }

    public Maestro findById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Maestro no encontrado"));
    }

    public Maestro create(MaestroDto m) {
        if (m.getNombre() == null || m.getNombre().isBlank()) {
            throw new BadRequestException("Nombre requerido");
        }
        return repo.save(MaestroService.toEntity(m));
    }

    public Maestro update(UUID id, MaestroDto m) {
        repo.findById(id).orElseThrow(() -> new NotFoundException("Maestro no encontrado"));
        return repo.save(MaestroService.toEntityWithId(id, m));
    }

    public Maestro patch(UUID id, MaestroDto m) {
        Maestro maestro = repo.findById(id).orElseThrow(() -> new NotFoundException("Maestro no encontrado"));
        if (m.getNombre() != null) {
            maestro.setNombre(m.getNombre());
        } else if (m.getEspecialidad() != null) {
            maestro.setEspecialidad(m.getEspecialidad());
        } else {
            throw new BadRequestException("El campo no existe");
        }
        return repo.save(maestro);
    }

    public void delete(UUID id) {
        repo.findById(id).orElseThrow(() -> new NotFoundException("Maestro no encontrado"));
        repo.deleteById(id);
    }

    private static Maestro toEntity(MaestroDto m) {
        return Maestro.builder().nombre(m.getNombre()).especialidad(m.getEspecialidad()).build();
    }

    private static Maestro toEntityWithId(UUID id, MaestroDto m) {
        return Maestro.builder().id(id).nombre(m.getNombre()).especialidad(m.getEspecialidad()).build();
    }

    public List<Maestro> filtrarPorEspecialidad(String especialidad) {
        if (!esEspecialidadValida(especialidad.toUpperCase())) {
            throw new BadRequestException("La especialidad no existe");
        }
        return repo.findAll().stream().filter(m -> m.getEspecialidad().name().equals(especialidad.toUpperCase())).toList();
    }

    private boolean esEspecialidadValida(String especialidad) {
        for (Especialidad e : Especialidad.values()) {
            if (e.name().equals(especialidad)) {
                return true;
            }
        }
        return false;
    }
}
