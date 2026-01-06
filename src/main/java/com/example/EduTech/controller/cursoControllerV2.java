package com.example.EduTech.controller;

import com.example.EduTech.model.curso;

//Importar las librerias de swagger para la documentacion de las API
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.EduTech.assemblers.cursoModelAssembler;
//Importar assembler para HATEOAS

//Importar clases necesarias para usar HATEOAS
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

//Importar las clases HATEOAS EntityModel u CollectionModel para manejar los modelos de respuesta
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;
//Importar clases de responseEntity para manejar las respuestas HTTP
import org.springframework.http.ResponseEntity;
//Importar stream y colecciones para manejar la lista de cursos en java
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v2/cursos")
@Tag(name="Curso",description = "Operaciones sobre el curso")
public class cursoControllerV2 {
    
    @Autowired
    private com.example.EduTech.service.cursoService cursoService;

    //Inyectar el assembler de curso
    @Autowired
    private cursoModelAssembler assembler;


    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Desplegar el catalogo de los cursos",description = "Mostrar una lista con todos los cursos disponibles")
    public CollectionModel<EntityModel<curso>> listarCursos() {
      //Obtener la lista de libros y la convertiremos en EntityModel usando el assembler
      List<EntityModel<curso>>curso=cursoService.getCurso().stream()
      .map(assembler::toModel)
      .collect(Collectors.toList());
        return CollectionModel.of(curso,linkTo(methodOn(cursoControllerV2.class).listarCursos()).withSelfRel());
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

     @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
     @Operation(summary = "Agregar curso",description = "Añadir un curso a la lista")
     public ResponseEntity<EntityModel<curso>> agregar(@PathVariable curso c) {
      curso crear= cursoService.agregarCurso(c);
        return ResponseEntity
        .created(linkTo(methodOn(cursoControllerV2.class).buscarCursoId(crear.getId())).toUri())
        .body(assembler.toModel(crear));
     }

     @PutMapping(value = "{id}",produces = MediaTypes.HAL_JSON_VALUE)
     @Operation(summary = "Actualizar curso por id",description = "Actualiza un curso del catalogo por su ID")
      public curso update(@PathVariable curso c) {
         return cursoService.updateCurso(c);
     }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Eliminar curso por id",description = "Elimina un curso del catalogo por su ID")
    public String delete(@PathVariable int id) {
         return cursoService.deleteCurso(id);
     }
     
     
    
}
