package com.example.academia_jedi.services;

import com.example.academia_jedi.entities.Maestro;
import com.example.academia_jedi.entities.Padawan;
import com.example.academia_jedi.exceptions.BadRequestException;
import com.example.academia_jedi.exceptions.NotFoundException;
import com.example.academia_jedi.repositories.MaestroRepository;
import com.example.academia_jedi.repositories.PadawanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AsignacionService {
    private final MaestroRepository maestroRepo;
    private final PadawanRepository padawanRepo;

    public AsignacionService(MaestroRepository maestroRepo, PadawanRepository padawanRepo) {
        this.maestroRepo = maestroRepo;
        this.padawanRepo = padawanRepo;
    }

    public void asignarPadawan(UUID maestroId, UUID padawanId) {
        Maestro maestro = maestroRepo.findById(maestroId).orElseThrow(() -> new NotFoundException("Maestro no encontrado"));
        padawanRepo.findById(padawanId).orElseThrow(() -> new NotFoundException("Padawan no encontrado"));
        if (maestro.getPadawanIds().contains(padawanId)) {
            throw new BadRequestException("El padawan ya esta asignado a este maestro");
        }
        Maestro maestroAnterior = maestroRepo.findAll().stream().filter(m -> m.getPadawanIds().contains(padawanId)).findFirst().orElse(null);
        if (maestroAnterior != null) {
            maestroAnterior.getPadawanIds().remove(padawanId);
            maestroRepo.save(maestroAnterior);
        }
        maestro.getPadawanIds().add(padawanId);
        maestroRepo.save(maestro);
    }

    public List<Padawan> padawansDeMaestro(UUID maestroId) {
        Maestro maestro = maestroRepo.findById(maestroId).orElseThrow(() -> new NotFoundException("Maestro no encontrado"));
        return maestro.getPadawanIds().stream().map(id -> padawanRepo.findById(id).orElse(null)).toList();
    }
}
