package com.example.EduTech.service;

import com.example.EduTech.model.Reporte;
import com.example.EduTech.repository.reporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class reporteService {
    @Autowired
    private reporteRepository reporteRepository;

    public Reporte crearReporte(Reporte reporte) {
        reporte.setFechaCreacion(LocalDateTime.now());
        return reporteRepository.save(reporte);
    }

    public List<Reporte> obtenerTodosLosReportes() {
        return reporteRepository.findAll();
    }

    public Optional<Reporte> obtenerReportePorId(Long id) {
        return reporteRepository.findById(id);
    }

    public List<Reporte> obtenerReportesPorCreador(String creador) {
        return reporteRepository.findByCreador(creador);
    }

    public void eliminarReporte(Long id) {
        reporteRepository.deleteById(id);
    }
}
