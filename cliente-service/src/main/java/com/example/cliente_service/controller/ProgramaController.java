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

import com.example.cliente_service.dto.ProgramaDTO;
import com.example.cliente_service.model.Programa;
import com.example.cliente_service.service.ProgramaService;

@RestController
@RequestMapping("/api/programas")
public class ProgramaController {

    private final ProgramaService programaService;

    public ProgramaController(ProgramaService programaService) {
        this.programaService = programaService;
    }

    @GetMapping
    public ResponseEntity<List<ProgramaDTO>> listar(@RequestParam(required = false) String q) {
        List<ProgramaDTO> dtos = programaService.listar(q).stream().map(ProgramaDTO::fromModel).toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgramaDTO> obtener(@PathVariable Long id) {
        return programaService.obtener(id)
                .map(p -> ResponseEntity.ok(ProgramaDTO.fromModel(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProgramaDTO> crear(@RequestBody ProgramaDTO dto) {
        Programa guardado = programaService.guardar(dto.toModel());
        return ResponseEntity.ok(ProgramaDTO.fromModel(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgramaDTO> actualizar(@PathVariable Long id, @RequestBody ProgramaDTO dto) {
        if (programaService.obtener(id).isEmpty()) return ResponseEntity.notFound().build();
        Programa actualizado = programaService.actualizar(id, dto.toModel());
        return ResponseEntity.ok(ProgramaDTO.fromModel(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (programaService.obtener(id).isEmpty()) return ResponseEntity.notFound().build();
        programaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
