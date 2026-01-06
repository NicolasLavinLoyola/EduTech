package com.example.EduTech.controller;

import com.example.EduTech.model.curso;
import com.example.EduTech.service.cursoService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@WebMvcTest(cursoController.class)
public class cursoControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private cursoService cursoService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void listarCursos_debeRetornarListaJson() throws Exception {
        List<curso> cursos = List.of(
            new curso(1, "Python", "Analista programador", 15000, "Profesor Andres Campos", "2025-01-01"),
            new curso(2, "JavaScript Avanzado", "Ingieneria en Informatica", 20000, "Profesor Baltasar Moreno", "2025-02-01")
        );

        when(cursoService.getCurso()).thenReturn(cursos);

        mockMvc.perform(get("/api/v1/cursos"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].nombre").value("Python"));
    }

@Test
    void buscarCurso_porId() throws Exception {
        curso c = new curso(3, "Historia de la programacion", "Analista programador", 10000, "Profesor Carlos Beltran", "2025-03-01");

        when(cursoService.getCursoId(3)).thenReturn(c);

        mockMvc.perform(get("/api/v1/cursos/3"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(3));
    }

    @Test
    void totalCursosV2_debeRetornarCantidad() throws Exception {
        when(cursoService.totalCursosV2()).thenReturn(5);

        mockMvc.perform(get("/api/v1/cursos/total"))
            .andExpect(status().isOk())
            .andExpect(content().string("5"));
    }

    @Test
    void eliminarCurso_existente() throws Exception {
        when(cursoService.deleteCurso(1)).thenReturn("Curso eliminado");

        mockMvc.perform(delete("/api/v1/cursos/delete/1"))
            .andExpect(status().isOk())
            .andExpect(content().string("Curso eliminado"));
    }

  @Test
    void agregarCurso_debeRetornarCursoGuardado() throws Exception {
        curso nuevoCurso = new curso(4, "Base de datos ORACLE", "Analista programador", 18000, "Profesor Daniel Molina", "2025-04-01");
        when(cursoService.agregarCurso(any(curso.class))).thenReturn(nuevoCurso);
        mockMvc.perform(post("/api/v1/cursos/agregar/4")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(nuevoCurso)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nombre").value("Base de datos ORACLE"));
    }

    @Test
    void actualizarCurso_debeRetornarCursoActualizado() throws Exception {
        curso cursoActualizado = new curso(5, "Inglés avanzado para programadores", "Analista programador", 11000, "Profesor Esteban Quito", "2025-05-01");

        when(cursoService.updateCurso(any(curso.class))).thenReturn(cursoActualizado);

        mockMvc.perform(put("/api/v1/cursos/update/5")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(cursoActualizado)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nombre").value("Inglés avanzado para programadores"));
    }


}
