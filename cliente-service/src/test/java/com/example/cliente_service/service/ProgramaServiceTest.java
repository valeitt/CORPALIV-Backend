package com.example.cliente_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.cliente_service.model.Programa;
import com.example.cliente_service.repository.ProgramaRepository;

@ExtendWith(MockitoExtension.class)
class ProgramaServiceTest {

    @Mock
    private ProgramaRepository programaRepository;

    @InjectMocks
    private ProgramaService service;

    @Test
    void listarSinFiltroDevuelveTodos() {
        when(programaRepository.findAll()).thenReturn(programasDePrueba());

        assertEquals(2, service.listar(null).size());
        assertEquals(2, service.listar("").size());
    }

    @Test
    void listarConFiltroBuscaEnTituloDescripcionYCategoria() {
        when(programaRepository.findAll()).thenReturn(programasDePrueba());

        List<Programa> resultados = service.listar("escuela");

        assertEquals(1, resultados.size());
        assertEquals("Escuela Jan Van Dijk", resultados.get(0).getTitulo());
    }

    @Test
    void listarConFiltroSinCoincidenciasDevuelveVacio() {
        when(programaRepository.findAll()).thenReturn(programasDePrueba());

        assertTrue(service.listar("deportes").isEmpty());
    }

    private List<Programa> programasDePrueba() {
        return List.of(
                new Programa(1L, "Escuela Jan Van Dijk", "Educación inclusiva", "Educación", null),
                new Programa(2L, "Alba Lab", "Inclusión laboral", "Trabajo", null)
        );
    }
}
