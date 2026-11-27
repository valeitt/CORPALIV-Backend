package com.example.cliente_service.dto;

import com.example.cliente_service.model.ProductoCatalogo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoCatalogoDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private String categoria;
    private Double precio;
    private String imagenUrl;

    public ProductoCatalogo toModel() {
        return new ProductoCatalogo(id, nombre, descripcion, categoria, precio, imagenUrl);
    }

    public static ProductoCatalogoDTO fromModel(ProductoCatalogo p) {
        if (p == null) return null;
        return new ProductoCatalogoDTO(p.getId(), p.getNombre(), p.getDescripcion(),
                p.getCategoria(), p.getPrecio(), p.getImagenUrl());
    }
}
