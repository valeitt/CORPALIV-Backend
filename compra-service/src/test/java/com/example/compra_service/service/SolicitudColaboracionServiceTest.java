package com.example.compra_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.compra_service.model.SolicitudColaboracion;
import com.example.compra_service.repository.SolicitudColaboracionRepository;

@ExtendWith(MockitoExtension.class)
class SolicitudColaboracionServiceTest {

    @Mock
    private SolicitudColaboracionRepository repository;

    @InjectMocks
    private SolicitudColaboracionService service;

    @Test
    void guardarAsignaEstadoRecibida() {
        SolicitudColaboracion solicitud = new SolicitudColaboracion();
        solicitud.setNombre("Prueba");
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        SolicitudColaboracion guardada = service.guardar(solicitud);

        assertEquals("RECIBIDA", guardada.getEstado());
        assertNull(guardada.getId());
        assertNotNull(guardada.getFecha());
    }

    @Test
    void permiteRecibidaAEnRevision() {
        SolicitudColaboracion solicitud = nuevaSolicitud("RECIBIDA");
        when(repository.findById(1L)).thenReturn(Optional.of(solicitud));
        when(repository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        SolicitudColaboracion actualizada = service.cambiarEstado(1L, "EN_REVISION");

        assertEquals("EN_REVISION", actualizada.getEstado());
    }

    @Test
    void rechazaTransicionInvalida() {
        SolicitudColaboracion solicitud = nuevaSolicitud("ACEPTADA");
        when(repository.findById(2L)).thenReturn(Optional.of(solicitud));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cambiarEstado(2L, "RECIBIDA")
        );
    }

    private SolicitudColaboracion nuevaSolicitud(String estado) {
        SolicitudColaboracion solicitud = new SolicitudColaboracion();
        solicitud.setId(1L);
        solicitud.setNombre("Prueba");
        solicitud.setEmail("prueba@corpaliv.cl");
        solicitud.setEstado(estado);
        return solicitud;
    }
}
