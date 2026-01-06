package com.example.EduTech.assemblers;
import com.example.EduTech.controller.ReporteControllerV2;
import com.example.EduTech.model.Reporte;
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
public class ReporteModelAssembler implements RepresentationModelAssembler<Reporte, EntityModel<Reporte>>{    
 @Override
 public @NonNull EntityModel<Reporte>toModel(Reporte repo){
    return EntityModel.of(repo,
    linkTo(methodOn(ReporteControllerV2.class).obtenerReportePorId(repo.getId())).withSelfRel(),
    linkTo(methodOn(ReporteControllerV2.class).crearReporte(repo)).withRel("Agregar"),
    linkTo(methodOn(ReporteControllerV2.class).eliminarReporte(repo.getId())).withRel("Eliminar"),
    linkTo(methodOn(ReporteControllerV2.class).obtenerTodosLosReportes()).withRel("Reportes")
    );
 }    
}
