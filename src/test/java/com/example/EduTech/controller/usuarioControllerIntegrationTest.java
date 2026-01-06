package com.example.EduTech.controller;

import com.example.EduTech.model.usuario;
import com.example.EduTech.service.usuarioService;

//importar ObjetctMapper para convertir objetos a JSON 
import com.fasterxml.jackson.databind.ObjectMapper;

//import las anotaciones de prueba de JUnite
import org.junit.jupiter.api.Test;

//import las anotaciones de Spring para inyectar las dependencias de  Maven
import org.springframework.beans.factory.annotation.Autowired;

//import para importar la anotacion para prueba de controladores web 
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

//importar la anotacion para simular beans de Spring
import org.springframework.boot.test.mock.mockito.MockBean;

//importar el tipo de contenido MediaType para las peticiones HTTP
import org.springframework.http.MediaType;

//Importar el mockMvc para realizar peticiones HTTP simuladas 
import org.springframework.test.web.servlet.MockMvc;

//importar las clases necesarias para realizar peticiones HTTP simuladas 
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

//importar las clases necesarias para verificar los resultados de las peticiones HTTP simuladas 
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

//importar any para simular los metodos de servicio 
import static org.mockito.ArgumentMatchers.any;

//importar Mockito para simular el comportamiento de los metodos del servicio
import static org.mockito.Mockito.when;

import java.util.Optional;

@WebMvcTest(usuarioController.class)//Anotacion para crear pruebas especificas al controlador web
public class usuarioControllerIntegrationTest {
    //Usar la anotacion Autowired para inyectar MockMvc y realizar peticiones HTTP simuladas
    @Autowired
    private MockMvc mockMvc;
    //Simular el servicio usuario 
    @MockBean
    private usuarioService usuarioService;

    //Usar la anotacion Autowired para crear con la clase ObjectMapperobjetos a JSON 
    @Autowired
    private ObjectMapper objectMapper;

    //Usar la anotacion Test para simular un registro de un nuevo usuario 
    @Test
    void registraUsuarios_ReturnGuardado() throws Exception {
        usuario newuser = new usuario(); //Crear una  instancia de usurario
        newuser.setNombre("Carlos");
        newuser.setEmail("carlos@gmail.com");
        newuser.setPassword("1234");

        //Simular si el objeto Carlos existe
        when(usuarioService.registrarUsuario(any(usuario.class))).thenReturn(newuser);

        //Simular la peticion del Post para registrar usuarios 
        mockMvc.perform(post("/api/v1/usuarios/registrar")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(newuser)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nombre").value("Carlos"))
            .andExpect(jsonPath("$.email").value("carlos@gmail.com"))
            .andExpect(jsonPath("$.password").value("1234"));  
    }

    //TEST PARA SIMULAR EL INICIO DE SESION DE UN USUARIO INEXISTENTE
    @Test
    void loginUsuario_returnError() throws Exception{
        usuario userError = new usuario();
        userError.setEmail("noexiste@gmail.com");
        userError.setPassword("1234");

        //Simular el login con un usuario inexistente
        when(usuarioService.autenticar("noexiste@gmail.com", "1234")).thenReturn(Optional.empty());

        //Realizar la simulacion de la peticion POST para iniciar sesion 
        mockMvc.perform(post("/api/v1/usuarios/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(userError)))
            .andExpectAll(status().isOk())
            .andExpect(jsonPath("$.result").value("error"));                                         
    }
}
