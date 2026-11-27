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

import com.example.cliente_service.dto.ProductoCatalogoDTO;
import com.example.cliente_service.model.ProductoCatalogo;
import com.example.cliente_service.service.ProductoCatalogoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoCatalogoController {

    private final ProductoCatalogoService productoService;

    public ProductoCatalogoController(ProductoCatalogoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoCatalogoDTO>> listar(@RequestParam(required = false) String q) {
        List<ProductoCatalogoDTO> dtos = productoService.listar(q).stream()
                .map(ProductoCatalogoDTO::fromModel).toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoCatalogoDTO> obtener(@PathVariable Long id) {
        return productoService.obtener(id)
                .map(p -> ResponseEntity.ok(ProductoCatalogoDTO.fromModel(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductoCatalogoDTO> crear(@RequestBody ProductoCatalogoDTO dto) {
        ProductoCatalogo guardado = productoService.guardar(dto.toModel());
        return ResponseEntity.ok(ProductoCatalogoDTO.fromModel(guardado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoCatalogoDTO> actualizar(@PathVariable Long id,
            @RequestBody ProductoCatalogoDTO dto) {
        if (productoService.obtener(id).isEmpty()) return ResponseEntity.notFound().build();
        ProductoCatalogo actualizado = productoService.actualizar(id, dto.toModel());
        return ResponseEntity.ok(ProductoCatalogoDTO.fromModel(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (productoService.obtener(id).isEmpty()) return ResponseEntity.notFound().build();
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
