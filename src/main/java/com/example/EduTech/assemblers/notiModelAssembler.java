package com.example.EduTech.assemblers;

import com.example.EduTech.controller.notiControllerV2;
import com.example.EduTech.model.noti;

//Importar la clase STATIC para crear los enlaces HATEOAS
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

//Importar la clase EntityModel para usar los HATEOAS
import org.springframework.hateoas.EntityModel;              
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

//Importar la anotacion NonNULL para indicar que el metodo no acepta valores nullos
import org.springframework.lang.NonNull;

//Agregar la anotacion @Component para indicar que la clase usuarioModelAssembler es un componente String
// y puede ser inyectada en otros componentes o controladores
@Component
public class notiModelAssembler implements RepresentationModelAssembler<noti, EntityModel<noti>> {
    @Override
    public @NonNull EntityModel<noti> toModel(noti noti){
        return EntityModel.of(noti,
       linkTo(methodOn(notiControllerV2.class).listarNoti()).withRel("Notificaciones"),
       linkTo(methodOn(notiControllerV2.class).eliminarNoti(noti.getId())).withRel("eliminar"),
       linkTo(methodOn(notiControllerV2.class).actualizarNoti(noti.getId(), noti)).withRel("Actualizar")
        
        );

    }
}
