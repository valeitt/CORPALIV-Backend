package com.example.cliente_service.dto;

import com.example.cliente_service.model.Programa;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgramaDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String imagenUrl;

    public Programa toModel() {
        return new Programa(id, titulo, descripcion, categoria, imagenUrl);
    }

    public static ProgramaDTO fromModel(Programa p) {
        if (p == null) return null;
        return new ProgramaDTO(p.getId(), p.getTitulo(), p.getDescripcion(), p.getCategoria(), p.getImagenUrl());
    }
}
