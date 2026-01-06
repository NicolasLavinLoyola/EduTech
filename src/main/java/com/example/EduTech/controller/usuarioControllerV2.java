package com.example.EduTech.controller;
import com.example.EduTech.model.usuario;
import com.example.EduTech.service.usuarioService;


import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

//Importar assembler para HATEOAS
import com.example.EduTech.assemblers.usuarioModelAssembler;

//Importar clases necesarias para 
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

//Importar las clases HATEOAS EntityModel u CollectionModel para manejar los modelos de respuesta
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;

//Importar clases de responseEntity para manejar las respuestas HTTP
import org.springframework.http.ResponseEntity;

//Importar las librerias de swagger para la documentacion de las API
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name="Usuario",description = "Operaciones sobre el usuario")

@RestController
@RequestMapping("/api/v2/usuarios")// Url base para las peticiones http
@CrossOrigin //Permitir peticiones desde cualquier origen
public class usuarioControllerV2 {
    @Autowired
    private usuarioService serv;
    
//Inyectar el assembler
@Autowired
private usuarioModelAssembler assembler;
    //Agregamos 
    @PostMapping(value = "/registrar",produces=MediaTypes.HAL_JSON_VALUE)//metodo para registrar un usuario en la tabla usuario
    @Operation(summary = "Registrar usuario",description = "Registra un nuevo usuario al sistema")
    public ResponseEntity<EntityModel<usuario>> registrar(@RequestBody usuario u) {
        
        usuario creado=serv.registrarUsuario(u);
        return ResponseEntity .created(linkTo(methodOn(usuarioControllerV2.class).registrar(creado)).toUri())
        .body(assembler.toModel(creado));
    }
    //Metodo para autenticar usuario
    @PostMapping(value="/login",produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary ="Login usuario",description = "Valida las credenciales del usuario para que ingrese al sistema")
    public  ResponseEntity<EntityModel<Map<String,String>>>login(@RequestBody usuario u){

        Optional<usuario> user= serv.autenticar(u.getEmail(), u.getPassword());
        Map<String,String> response= new HashMap<>();
        if(user.isPresent()){
            response.put("result", "OK");
            response.put("nombre", user.get().getNombre());
        }else{

            response.put("result","error" );
        }
        EntityModel<Map<String,String>> model=EntityModel.of(response);
        model.add(linkTo(methodOn(usuarioControllerV2.class).login(u)).withSelfRel());
        model.add(linkTo(methodOn(usuarioControllerV2.class).registrar(new usuario())).withRel("registrar"));
        return ResponseEntity.ok(model);
    }
    

    


}
