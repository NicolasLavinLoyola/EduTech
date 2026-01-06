package com.example.EduTech.controller;

import com.example.EduTech.model.noti;
import com.example.EduTech.service.notiService;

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
//import static org.mockito.Mockito.doNothing;
//importar Mockito para simular el comportamiento de los metodos del servicio
import static org.mockito.Mockito.when;


import java.util.List;



@WebMvcTest(notiController.class)
public class notiControllerIntegrationTest {
    //Usar la anotacion Autowired para inyectar MockMvc y realizar peticiones HTTP simuladas
    @Autowired
    private MockMvc mockMvc;

    //Simular el servicio usuario 
    @MockBean
    private notiService notiService;

    //Usar la anotacion Autowired para crear con la clase ObjectMapperobjetos a JSON 
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void listarNotificaciones_debeRetornarListaJson() throws Exception{
        List<noti> notis = List.of(
            new noti(1, "Compra completada correctamente"),
            new noti(2, "Nuevo video disponible")
        );

        when(notiService.getNotis()).thenReturn(notis);

        mockMvc.perform(get("/api/v1/noti"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("[0].mensaje").value("Compra completada correctamente"));
    }

    @Test
    void agregarNoti_debeGuardarYRetornarNoti() throws Exception {
        noti newNoti = new noti(0, "Prueba de notificaciones");
        
        when (notiService.saveNoti(any(noti.class))).thenReturn(newNoti);

        mockMvc.perform(post("/api/v1/noti")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(newNoti)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.mensaje").value("Prueba de notificaciones"));
    }

    @Test
    void actualizarNoti_debeRetornarNotiActualizada() throws Exception{
        noti updateNoti = new noti(1, "Compra Cancelada");

        when(notiService.updateNoti(any(noti.class))).thenReturn(updateNoti);

        mockMvc.perform(put("/api/v1/noti/1")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(updateNoti)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.mensaje").value("Compra Cancelada"));
    }

    @Test 
    void eliminarNoti_existente() throws Exception{
        when(notiService.deleteNoti(1)).thenReturn("Notificacion Eliminada");

        mockMvc.perform(delete("/api/v1/noti/1"))
            .andExpect(status().isOk())
            .andExpect(content().string("Notificacion Eliminada"));
    }

    @Test
    void totalNotiV2_debeRetornarCantidad() throws Exception{
        when(notiService.totalNotiV2()).thenReturn(5);

        mockMvc.perform(get("/api/v1/noti/total"))
            .andExpect(status().isOk())
            .andExpect(content().string("5"));
    }
}
