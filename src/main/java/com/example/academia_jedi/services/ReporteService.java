package com.example.academia_jedi.services;

import com.example.academia_jedi.dto.ReporteResponse;
import com.example.academia_jedi.repositories.MaestroRepository;
import com.example.academia_jedi.repositories.PadawanRepository;
import org.springframework.stereotype.Service;

@Service
public class ReporteService {
    private final MaestroRepository maestroRepo;
    private final PadawanRepository padawanRepo;

    public ReporteService(MaestroRepository maestroRepo, PadawanRepository padawanRepo) {
        this.maestroRepo = maestroRepo;
        this.padawanRepo = padawanRepo;
    }

    public ReporteResponse reporte() {
        int totalPadawansConMaestros = maestroRepo.findAll().stream()
                .mapToInt(
                m -> m.getPadawanIds().size()
                ).sum();
        return ReporteResponse.builder()
                .totalMaestros(maestroRepo.findAll().size())
                .totalPadawans(padawanRepo.findAll().size())
                .promPadawansPorMaestro((double)totalPadawansConMaestros / maestroRepo.findAll().size())
                .build();
    }
}
