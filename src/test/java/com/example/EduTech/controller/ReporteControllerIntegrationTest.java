package com.example.EduTech.controller;

import com.example.EduTech.model.Reporte;
import com.example.EduTech.service.reporteService;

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
import static org.mockito.Mockito.doNothing;
//importar Mockito para simular el comportamiento de los metodos del servicio
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@WebMvcTest(ReporteController.class)
public class ReporteControllerIntegrationTest {
    //Usar la anotacion Autowired para inyectar MockMvc y realizar peticiones HTTP simuladas
    @Autowired
    private MockMvc mockMvc;
    //Simular el servicio usuario 
    @MockBean
    private reporteService reporteService;

    //Usar la anotacion Autowired para crear con la clase ObjectMapperobjetos a JSON 
    @Autowired
    private ObjectMapper objectMapper;

    //Usar la anotacion Test para simular un registro de un nuevo reporte 
    @Test
    void ListarReporte_debeRetornarListaJson() throws Exception{
        List<Reporte> reportes = List.of(
            new Reporte(1L, "Video no corre", "El video de la clase de python no inicia", "CarlitosGamer1", LocalDateTime.now(), "Resuelto"),
            new Reporte(2L, "Pagina un poco lenta", "La pagina al momento de intentar conectarme cuando estoy de viaje en otro pais va lenta", "SusanaPerez", LocalDateTime.now(), "Pendiente")
        );

        when(reporteService.obtenerTodosLosReportes()).thenReturn(reportes);
        
        
        mockMvc.perform(get("/api/v1/reportes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].asunto").value("Video no corre"));
    }

    //Test para simular que se agrega un reporte 
    @Test
    void agregarReporte_debeGuardarYRetornarUnReporte() throws Exception{
        Reporte repo = new Reporte(1L, "Video no corre", "El video de la clase de python no inicia", "CarlitosGamer1", LocalDateTime.now(), "Resuelto");

        when(reporteService.crearReporte(any(Reporte.class))).thenReturn(repo);

        mockMvc.perform(post("/api/v1/reportes")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(repo)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.asunto").value("Video no corre"))
            .andExpect(jsonPath("$.creador").value("CarlitosGamer1"));
    }

    @Test
    void buscarReporte_porID_existente() throws Exception{
        Reporte repo = new Reporte (6L, "No me deja iniciar sesion en otros computadores", "La pagina no me deja iniciar sesion en otros computadores ajenos al mio", "SaraTWICE", LocalDateTime.now(), "Resuelto");

        when(reporteService.obtenerReportePorId(6L)).thenReturn(Optional.of(repo));

        mockMvc.perform(get("/api/v1/reportes/6"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.asunto").value("No me deja iniciar sesion en otros computadores"));
    }

    @Test
    void buscarReporte_porID_Inexistente() throws Exception{
        when(reporteService.obtenerReportePorId(345L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/v1/reportes/345"))
            .andExpect(status().isNotFound());
    }

    @Test 
    void eliminarReporte_existente() throws Exception{
        doNothing().when(reporteService).eliminarReporte(3L);

        mockMvc.perform(delete("/api/v1/reportes/3"))
            .andExpect(status().isNoContent());
    }
}
