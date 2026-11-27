package com.example.cliente_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.cliente_service.model.ProductoCatalogo;
import com.example.cliente_service.repository.ProductoCatalogoRepository;

@Service
public class ProductoCatalogoService {

    private final ProductoCatalogoRepository productoRepository;

    public ProductoCatalogoService(ProductoCatalogoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public ProductoCatalogo guardar(ProductoCatalogo producto) {
        return productoRepository.save(producto);
    }

    public List<ProductoCatalogo> listar(String q) {
        if (q == null || q.isBlank()) return productoRepository.findAll();
        String filtro = q.toLowerCase();
        return productoRepository.findAll().stream()
                .filter(p -> contiene(p.getNombre(), filtro) || contiene(p.getDescripcion(), filtro)
                        || contiene(p.getCategoria(), filtro))
                .toList();
    }

    private boolean contiene(String texto, String filtro) {
        return texto != null && texto.toLowerCase().contains(filtro);
    }

    public Optional<ProductoCatalogo> obtener(Long id) {
        return productoRepository.findById(id);
    }

    public ProductoCatalogo actualizar(Long id, ProductoCatalogo producto) {
        producto.setId(id);
        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
