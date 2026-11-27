package com.example.compra_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.compra_service.dto.SolicitudColaboracionDTO;
import com.example.compra_service.model.SolicitudColaboracion;
import com.example.compra_service.service.SolicitudColaboracionService;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudColaboracionController {

    private final SolicitudColaboracionService solicitudService;

    public SolicitudColaboracionController(SolicitudColaboracionService solicitudService) {
        this.solicitudService = solicitudService;
    }

    @PostMapping
    public ResponseEntity<SolicitudColaboracionDTO> crear(
            @RequestBody SolicitudColaboracionDTO dto) {
        SolicitudColaboracion guardada = solicitudService.guardar(dto.toModel());
        return ResponseEntity.ok(SolicitudColaboracionDTO.fromModel(guardada));
    }

    @GetMapping
    public ResponseEntity<List<SolicitudColaboracionDTO>> listar() {
        List<SolicitudColaboracionDTO> dtos = solicitudService.listar().stream()
                .map(SolicitudColaboracionDTO::fromModel).toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudColaboracionDTO> obtener(@PathVariable Long id) {
        return solicitudService.obtener(id)
                .map(s -> ResponseEntity.ok(SolicitudColaboracionDTO.fromModel(s)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        try {
            SolicitudColaboracion actualizada = solicitudService.cambiarEstado(id, body.get("estado"));
            return ResponseEntity.ok(SolicitudColaboracionDTO.fromModel(actualizada));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
