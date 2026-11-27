package com.example.compra_service.dto;

import com.example.compra_service.model.SolicitudColaboracion;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolicitudColaboracionDTO {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private String organizacion;
    private String tipo;
    private String mensaje;
    private String estado;
    private String fecha;

    public SolicitudColaboracion toModel() {
        return new SolicitudColaboracion(id, nombre, email, telefono, organizacion,
                tipo, mensaje, estado, fecha);
    }

    public static SolicitudColaboracionDTO fromModel(SolicitudColaboracion s) {
        if (s == null) return null;
        return new SolicitudColaboracionDTO(s.getId(), s.getNombre(), s.getEmail(), s.getTelefono(),
                s.getOrganizacion(), s.getTipo(), s.getMensaje(), s.getEstado(), s.getFecha());
    }
}
