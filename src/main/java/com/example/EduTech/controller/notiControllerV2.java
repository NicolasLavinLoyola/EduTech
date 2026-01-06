package com.example.EduTech.controller;

import com.example.EduTech.assemblers.cursoModelAssembler;
import com.example.EduTech.assemblers.notiModelAssembler;
import com.example.EduTech.model.curso;
import com.example.EduTech.model.noti;
import com.example.EduTech.service.notiService;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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


//Importar las librerias de swagger para la documentacion de las API
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v2/noti")
@Tag(name="notificacion",description = "Notificaciones sobre el curso")
public class notiControllerV2 {
    
    @Autowired
    private notiService notiService;
    //Inyectar el assembler de curso
    @Autowired
    private notiModelAssembler assembler;
    
    @Operation(summary = "Desplegar notificaciones",description = "Mostrar una lista con todas las notificaciones")
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<noti>>listarNoti() {
              List<EntityModel<noti>>noti=notiService.getNotis().stream()
      .map(assembler::toModel)
      .collect(Collectors.toList());
        return CollectionModel.of(noti,linkTo(methodOn(notiControllerV2.class).listarNoti()).withSelfRel());

    }

    @PostMapping
    @Operation(summary = "Agregar notificacion",description = "Agregar una notificacion nueva a la pagina")
    public noti agregarNoti(@RequestBody noti noti){
        return notiService.saveNoti(noti);
    }



    @PutMapping("{id}")
    @Operation(summary = "Actualizar notificacion",description = "Actualizar una notificacion existente por una nueva")
    public noti actualizarNoti(@PathVariable int id, @RequestBody noti noti){
        return notiService.updateNoti(noti);
    }

    @DeleteMapping("{id}")
    @Operation(summary = "Eliminar notificacion",description = "Elimina una notificacion existente")
    public String eliminarNoti(@PathVariable int id){
        return notiService.deleteNoti(id);
    }

    @GetMapping("/total")
    @Operation(summary = "Contar las notificiones",description = "Devuelve el total de notificaciones que hay creadas")
    public int totalNotiV2(){
        return notiService.totalNotiV2();
    }
}
