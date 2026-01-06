package com.example.EduTech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.EduTech.assemblers.carritoModelAssembler;

import com.example.EduTech.model.curso;
import com.example.EduTech.service.cursoService;

import java.util.*;
//Importar las librerias de swagger para la documentacion de las API
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
//Importar clases necesarias para usar HATEOAS
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

//Importar las clases HATEOAS EntityModel u CollectionModel para manejar los modelos de respuesta
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.MediaTypes;
//Importar clases de responseEntity para manejar las respuestas HTTP
//Importar stream y colecciones para manejar la lista de cursos en java
import java.util.stream.Collectors;



@RestController
@RequestMapping("/api/v2/carrito")
//La operacion Tag se usa para agrupar y etiquetar los controladores dentro de la documentacion
@Tag(name="Carrito de compras",description = "Operaciones sobre el carrito de compras")
public class carritoControllerV2 {
    private final List<curso> carrito=new ArrayList<>();
    @Autowired
    private cursoService cursoServ;
   
    //Inyectar el assembler de curso
    @Autowired
    private carritoModelAssembler assembler;
    //Metodo para agregar un libro al carro de compras
        @Operation(summary = "Agregar un producto al carrito de compras",description = "Añadir un curso al carrito de compras por su ID")
        @PostMapping("/agregar/{id}")
        public String agregar(@PathVariable int id) {
           curso curso =cursoServ.getCursoId(id);
           if(curso!=null){
            carrito.add(curso);
            return  "Curso agregado al carrito:"+curso.getNombre();
           } 
           
           return  "Curso no fue encontrado";

        }
        
        @Operation(summary = "Mostrar todos los productos del carrito",description = "Muestra todos los cursos agregados al carrito de compras")   
   @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<curso>>verCarrito() {
              List<EntityModel<curso>>curso=cursoServ.getCurso().stream()
      .map(assembler::toModel)
      .collect(Collectors.toList());
        return CollectionModel.of(curso,linkTo(methodOn(cursoControllerV2.class).listarCursos()).withSelfRel());

    }

    //Metodo para eliminar items del carrito
    @Operation(summary = "Eliminar un producto del carrito de compras",description = "Elimina un curso del carrito de compras por su ID")
    @DeleteMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable int id){
        boolean eliminar=carrito.removeIf(curso->curso.getId()==id);
        return eliminar ? "Curso eliminado del carrito":"Libro no fue encontrado";
    }
    //Metodo para vaciar carro
    @Operation(summary = "Vaciar el carrito de compras",description = "Elimina todos los cursos del carrito de compras")
    @DeleteMapping("/vaciar")
    public String vaciarCarrito(){
        carrito.clear();
        return "Carrito vacio";
    }
    //Metodo para contar los cursos en el carrito
    @GetMapping("/total")
    @Operation(summary = "Contar los productos del carrito",description = "Devuelve el total de cursos en el carrito de compras")
    public int totalCursos() {
        return carrito.size();
    }

}
