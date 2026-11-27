package com.example.cliente_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cliente_service.dto.HistoriaImpactoDTO;
import com.example.cliente_service.model.HistoriaImpacto;
import com.example.cliente_service.service.HistoriaImpactoService;

@RestController
@RequestMapping("/api/historias")
public class HistoriaImpactoController {

    private final HistoriaImpactoService historiaService;

    public HistoriaImpactoController(HistoriaImpactoService historiaService) {
        this.historiaService = historiaService;
    }

    @GetMapping
    public ResponseEntity<List<HistoriaImpactoDTO>> listar(@RequestParam(required = false) String q) {
        List<HistoriaImpactoDTO> dtos = historiaService.listar(q).stream()
                .map(HistoriaImpactoDTO::fromModel).toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoriaImpactoDTO> obtener(@PathVariable Long id) {
        return historiaService.obtener(id)
                .map(h -> ResponseEntity.ok(HistoriaImpactoDTO.fromModel(h)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HistoriaImpactoDTO> crear(@RequestBody HistoriaImpactoDTO dto) {
        HistoriaImpacto guardada = historiaService.guardar(dto.toModel());
        return ResponseEntity.ok(HistoriaImpactoDTO.fromModel(guardada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistoriaImpactoDTO> actualizar(@PathVariable Long id,
            @RequestBody HistoriaImpactoDTO dto) {
        if (historiaService.obtener(id).isEmpty()) return ResponseEntity.notFound().build();
        HistoriaImpacto actualizada = historiaService.actualizar(id, dto.toModel());
        return ResponseEntity.ok(HistoriaImpactoDTO.fromModel(actualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (historiaService.obtener(id).isEmpty()) return ResponseEntity.notFound().build();
        historiaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
