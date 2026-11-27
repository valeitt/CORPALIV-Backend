package com.example.compra_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.compra_service.model.SolicitudColaboracion;
import com.example.compra_service.repository.SolicitudColaboracionRepository;

@Service
public class SolicitudColaboracionService {

    public static final String RECIBIDA = "RECIBIDA";
    public static final String EN_REVISION = "EN_REVISION";
    public static final String ACEPTADA = "ACEPTADA";
    public static final String DESCARTADO = "DESCARTADO";

    private final SolicitudColaboracionRepository repository;

    public SolicitudColaboracionService(SolicitudColaboracionRepository repository) {
        this.repository = repository;
    }

    public SolicitudColaboracion guardar(SolicitudColaboracion solicitud) {
        solicitud.setId(null);
        solicitud.setEstado(RECIBIDA);
        if (solicitud.getFecha() == null || solicitud.getFecha().isBlank()) {
            solicitud.setFecha(LocalDateTime.now().toString());
        }
        return repository.save(solicitud);
    }

    public List<SolicitudColaboracion> listar() {
        return repository.findAll();
    }

    public Optional<SolicitudColaboracion> obtener(Long id) {
        return repository.findById(id);
    }

    public SolicitudColaboracion cambiarEstado(Long id, String estado) {
        SolicitudColaboracion solicitud = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada"));
        if (!transicionValida(solicitud.getEstado(), estado)) {
            throw new IllegalArgumentException("Transicion de estado no permitida: "
                    + solicitud.getEstado() + " -> " + estado);
        }
        solicitud.setEstado(estado);
        return repository.save(solicitud);
    }

    private boolean transicionValida(String actual, String nuevo) {
        if (nuevo == null) return false;
        return switch (actual == null ? "" : actual) {
            case RECIBIDA -> EN_REVISION.equals(nuevo) || DESCARTADO.equals(nuevo);
            case EN_REVISION -> ACEPTADA.equals(nuevo) || DESCARTADO.equals(nuevo);
            default -> false;
        };
    }
}
