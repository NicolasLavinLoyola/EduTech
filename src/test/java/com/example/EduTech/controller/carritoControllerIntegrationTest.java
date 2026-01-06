package com.example.EduTech.controller;
import com.example.EduTech.model.curso;
import com.example.EduTech.service.cursoService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@WebMvcTest(carritoController.class)
public class carritoControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private cursoService cursoServ;

    private curso cursoEjemplo;

    @BeforeEach
    void setUp() {
        cursoEjemplo = new curso(1, "Java Básico", "Programación", 30000, "Juan Pérez", "2025-05-15");
    }

    @Test
    void agregarCurso_alCarrito_debeResponderConfirmacion() throws Exception {
        when(cursoServ.getCursoId(1)).thenReturn(cursoEjemplo);

        mockMvc.perform(post("/api/v1/carrito/agregar/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Curso agregado al carrito:Java Básico"));
    }

    @Test
    void verCarrito_debeMostrarCursosAgregados() throws Exception {
        when(cursoServ.getCursoId(1)).thenReturn(cursoEjemplo);
        mockMvc.perform(post("/api/v1/carrito/agregar/1"));

        mockMvc.perform(get("/api/v1/carrito"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Java Básico"));
    }

    @Test
    void eliminarCurso_delCarrito_debeEliminarCorrectamente() throws Exception {
        when(cursoServ.getCursoId(1)).thenReturn(cursoEjemplo);
        mockMvc.perform(post("/api/v1/carrito/agregar/1"));

        mockMvc.perform(delete("/api/v1/carrito/eliminar/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Curso eliminado del carrito"));
    }

    @Test
    void vaciarCarrito_debeResponderCorrectamente() throws Exception {
        when(cursoServ.getCursoId(1)).thenReturn(cursoEjemplo);
        mockMvc.perform(post("/api/v1/carrito/agregar/1"));

        mockMvc.perform(delete("/api/v1/carrito/vaciar"))
                .andExpect(status().isOk())
                .andExpect(content().string("Carrito vacio"));
    }

    @Test
    void totalCursosCarrito_debeRetornarCantidad() throws Exception {
        when(cursoServ.getCursoId(1)).thenReturn(cursoEjemplo);
        mockMvc.perform(post("/api/v1/carrito/agregar/1"));

        mockMvc.perform(get("/api/v1/carrito/total"))
                .andExpect(status().isOk())
                .andExpect(content().string("2"));
    }
}
