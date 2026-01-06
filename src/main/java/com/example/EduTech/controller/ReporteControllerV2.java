package com.example.EduTech.controller;

import com.example.EduTech.model.Reporte;
import com.example.EduTech.service.reporteService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

//Importar las librerias de swagger para la documentacion de las API
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v2/reportes")
@CrossOrigin
@Tag(name="Reporte",description = "Operaciones sobre reporte")
public class ReporteControllerV2
 {
    @Autowired
    private reporteService repoService;

    @PostMapping
    @Operation(summary = "Creacion de reporte",description = "Registra un nuevo reporte en el sistema")
    public ResponseEntity<Reporte> crearReporte(@RequestBody Reporte reporte) {
        Reporte nuevoReporte = repoService.crearReporte(reporte);
        return new ResponseEntity<>(nuevoReporte, HttpStatus.CREATED);
    }

@GetMapping(produces =MediaTypes.HAL_JSON_VALUE )
    @Operation(summary = "Lista de reporte",description = "Muestra todos los reportes creados en el sistema")
     public ResponseEntity<List<Reporte>> obtenerTodosLosReportes(){
        List<Reporte> reportes = repoService.obtenerTodosLosReportes();
        return new ResponseEntity<>(reportes, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Buscar reporte",description = "Busca un reporte existente en el sistema por su id")
    public ResponseEntity<Reporte> obtenerReportePorId(@PathVariable Long id){
        return repoService.obtenerReportePorId(id)
                .map(reporte -> new ResponseEntity<>(reporte, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar reporte",description = "Elimina un reporte existente por su id")
    public ResponseEntity<Void> eliminarReporte(@PathVariable Long id){
        repoService.eliminarReporte(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
