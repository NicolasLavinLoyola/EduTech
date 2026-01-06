package com.example.EduTech.assemblers;
import com.example.EduTech.model.curso;
import com.example.EduTech.controller.cursoControllerV2; 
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
public class cursoModelAssembler implements RepresentationModelAssembler<curso,EntityModel<curso>> {
    @Override
    public @NonNull EntityModel<curso>toModel(curso curso){
        //El metodo Linkto se usa para crear los enlaces HATEOAS para cada API y el methodOn reconoce el metodo Rest 
        //del controller
        return EntityModel.of(curso,
        linkTo(methodOn(cursoControllerV2.class).buscarCursoId(curso.getId())).withSelfRel(),
        linkTo(methodOn(cursoControllerV2.class).listarCursos()).withRel("Cursos"),
        linkTo(methodOn(cursoControllerV2.class).delete(curso.getId())).withRel("eliminar"),
        linkTo(methodOn(cursoControllerV2.class).update(curso)).withRel("Actualizar")
        );
        

    }
}
