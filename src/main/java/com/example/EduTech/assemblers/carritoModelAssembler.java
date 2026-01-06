package com.example.EduTech.assemblers;
import com.example.EduTech.model.curso;

import com.example.EduTech.controller.carritoControllerV2; 
//Importar la clase STATIC para crear los enlaces HATEOAS
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

//Importar la clase EntityModel para usar los HATEOAS
import org.springframework.hateoas.EntityModel;              
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

//Importar la anotacion NonNULL para indicar que el metodo no acepta valores nullos
import org.springframework.lang.NonNull;

//Agregar la anotacion @Component para indicar que la clase carritoModelAssembler es un componente String y
// puede ser inyectada en otros componentes o controladores

@Component
public class carritoModelAssembler implements RepresentationModelAssembler<curso,EntityModel<curso>> {
    @Override
    public @NonNull EntityModel<curso> toModel(curso curso){
        return EntityModel.of(curso,
        linkTo(methodOn(carritoControllerV2.class).verCarrito()).withRel("Ver carrito"),
        linkTo(methodOn(carritoControllerV2.class).eliminarCurso(curso.getId())).withRel("Eliminar curso")                
        );
    }
}
