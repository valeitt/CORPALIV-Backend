package com.example.compra_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.compra_service.dto.ContactoDTO;
import com.example.compra_service.model.Contacto;
import com.example.compra_service.service.ContactoService;

@RestController
@RequestMapping("/api/contacto")
public class ContactoController {

    private final ContactoService contactoService;

    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }

    @PostMapping
    public ResponseEntity<ContactoDTO> crear(@RequestBody ContactoDTO dto) {
        Contacto guardado = contactoService.guardar(dto.toModel());
        return ResponseEntity.ok(ContactoDTO.fromModel(guardado));
    }

    @GetMapping
    public ResponseEntity<List<ContactoDTO>> listar() {
        List<ContactoDTO> dtos = contactoService.listar().stream()
                .map(ContactoDTO::fromModel).toList();
        return ResponseEntity.ok(dtos);
    }
}
