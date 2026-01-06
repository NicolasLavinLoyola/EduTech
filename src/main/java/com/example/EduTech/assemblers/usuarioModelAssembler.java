package com.example.EduTech.assemblers;
//Importar las clases necesarias para el modelo y el controlador
import com.example.EduTech.model.usuario;
import com.example.EduTech.controller.usuarioControllerV2; 
//Importar la clase STATIC para crear los enlaces HATEOAS
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
//Importar la clase EntityModel para usar los HATEOAS
import org.springframework.hateoas.EntityModel;              
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
//Importar la anotacion NonNULL para indicar que el metodo no acepta valores nullos
import org.springframework.lang.NonNull;
//Agregar la anotacion @Component para indicar que la clase usuarioModelAssembler es un componente String 
//y puede ser inyectada en otros componentes o controladores
@Component
public class usuarioModelAssembler 
implements RepresentationModelAssembler<usuario,EntityModel<usuario>>{//Es una clase que implementa 
    //RepresentationModelAssembler para convertir un objeto usuario en EntityModel
//Usar la anotacion @override para indicar que el siguiente metodo implementa un metodo de la interfaz 
//RepresentationModelAssembler
@Override
//Metodo EntityModel<usuario> para convertir un objeto de usuario y añadir los enlaces HATEOAS
public @NonNull EntityModel<usuario> toModel(usuario u){
    return EntityModel.of(u,
    linkTo(methodOn(usuarioControllerV2.class).registrar(null)).withSelfRel(),
    linkTo(methodOn(usuarioControllerV2.class).login(u)).withRel("login"));

}






}
