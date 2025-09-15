package com.example.academia_jedi.services;

import com.example.academia_jedi.dto.PadawanDto;
import com.example.academia_jedi.entities.Padawan;
import com.example.academia_jedi.entities.Rango;
import com.example.academia_jedi.exceptions.BadRequestException;
import com.example.academia_jedi.exceptions.NotFoundException;
import com.example.academia_jedi.repositories.PadawanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PadawanService {
    private final PadawanRepository repo;

    public PadawanService(PadawanRepository repo) {
        this.repo = repo;
    }

    public List<Padawan> findAll() {
        return repo.findAll();
    }

    public Padawan findById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Padawan no encontrado"));
    }

    public Padawan create(PadawanDto p) {
        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new BadRequestException("Nombre requerido");
        }
        return repo.save(PadawanService.toEntity(p));
    }

    public Padawan update(UUID id, PadawanDto p) {
        repo.findById(id).orElseThrow(() -> new NotFoundException("Padawan no encontrado"));
        return repo.save(PadawanService.toEntityWithId(id, p));
    }

    public Padawan patch(UUID id, PadawanDto p) {
        Padawan padawan = repo.findById(id).orElseThrow(() -> new NotFoundException("Padawan no encontrado"));
        if (p.getNombre() != null) {
            padawan.setNombre(p.getNombre());
        } else if (p.getRango() != null) {
            padawan.setRango(p.getRango());
        } else if (p.getNivel() != null) {
            padawan.setNivel(p.getNivel());
        } else {
            throw new BadRequestException("El campo no existe");
        }
        return repo.save(padawan);
    }

    public void delete(UUID id) {
        repo.findById(id).orElseThrow(() -> new NotFoundException("Padawan no encontrado"));
        repo.deleteById(id);
    }

    private static Padawan toEntity(PadawanDto p) {
        return Padawan.builder().nombre(p.getNombre()).rango(p.getRango()).nivel(p.getNivel()).build();
    }

    private static Padawan toEntityWithId(UUID id, PadawanDto p) {
        return Padawan.builder().id(id).nombre(p.getNombre()).rango(p.getRango()).nivel(p.getNivel()).build();
    }

    public List<Padawan> filtrarPorRango(String rango) {
        if (!esRangoValido(rango.toUpperCase())) {
            throw new BadRequestException("El rango no existe");
        }
        return repo.findAll().stream().filter(p -> p.getRango().name().equals(rango.toUpperCase())).toList();
    }

    private boolean esRangoValido(String rango) {
        for (Rango r : Rango.values()) {
            if (r.name().equals(rango)) {
                return true;
            }
        }
        return false;
    }
}
