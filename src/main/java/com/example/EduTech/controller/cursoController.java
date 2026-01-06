package com.example.EduTech.controller;

import com.example.EduTech.model.curso;

//Importar las librerias de swagger para la documentacion de las API
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;




@RestController
@RequestMapping("/api/v1/cursos")
@Tag(name="Curso",description = "Operaciones sobre el curso")
public class cursoController {
    
    @Autowired
    private com.example.EduTech.service.cursoService cursoService;

    @GetMapping
    @Operation(summary = "Desplegar el catalogo de los cursos",description = "Mostrar una lista con todos los cursos disponibles")
    public List<curso> listarCursos() {
        return cursoService.getCurso();
    }

    @GetMapping("{id}")
    @Operation(summary = "Buscar curso por nombre",description = "Busca un curso de la lista por su nombre ") 
    public curso buscarCursoId(@PathVariable int id) {
        return cursoService.getCursoId(id);
    }
    
    @GetMapping("/total")
    @Operation(summary = "Total de cursos",description = "Devuelve el total de cursos en el carrito de compras")

    public int totalCursosV2() {
        return cursoService.totalCursosV2();
    }

     @PostMapping("/agregar/{id}")
     @Operation(summary = "Agregar curso",description = "Añadir un curso a la lista")
     public curso agregar(@RequestBody curso c) {
         return cursoService.agregarCurso(c);
     }

     @PutMapping("/update/{id}")
     @Operation(summary = "Actualizar curso por id",description = "Actualiza un curso del catalogo por su ID")
      public curso update(@RequestBody curso c) {
         return cursoService.updateCurso(c);
     }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Eliminar curso por id",description = "Elimina un curso del catalogo por su ID")
    public String delete(@PathVariable int id) {
         return cursoService.deleteCurso(id);
     }
     
     
    
}
