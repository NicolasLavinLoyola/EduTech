package com.example.EduTech.controller;

import com.example.EduTech.model.noti;
import com.example.EduTech.service.notiService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/v1/noti")
@Tag(name="notificacion",description = "Notificaciones sobre el curso")

public class notiController {
    
    @Autowired
    private notiService notiService;
    
    @GetMapping
    @Operation(summary = "Desplegar notificaciones",description = "Mostrar una lista con todas las notificaciones")
    public List<noti> listarNoti(){
        return notiService.getNotis();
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
    @Operation(summary = "Contar las notificiones",description = "Devuelve el total de notificaciones")
    public int totalNotiV2(){
        return notiService.totalNotiV2();
    }
}
