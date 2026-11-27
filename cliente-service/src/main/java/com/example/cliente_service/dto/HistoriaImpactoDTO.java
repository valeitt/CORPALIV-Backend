package com.example.cliente_service.dto;

import com.example.cliente_service.model.HistoriaImpacto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoriaImpactoDTO {
    private Long id;
    private String titulo;
    private String persona;
    private String descripcion;
    private String imagenUrl;
    private String fecha;

    public HistoriaImpacto toModel() {
        return new HistoriaImpacto(id, titulo, persona, descripcion, imagenUrl, fecha);
    }

    public static HistoriaImpactoDTO fromModel(HistoriaImpacto h) {
        if (h == null) return null;
        return new HistoriaImpactoDTO(h.getId(), h.getTitulo(), h.getPersona(),
                h.getDescripcion(), h.getImagenUrl(), h.getFecha());
    }
}
