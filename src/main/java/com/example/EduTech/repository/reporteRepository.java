package com.example.EduTech.repository;

import com.example.EduTech.model.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface reporteRepository extends JpaRepository<Reporte, Long>{
    List<Reporte> findByCreador(String creador);
    List<Reporte> findByEstado(String estado);
}
