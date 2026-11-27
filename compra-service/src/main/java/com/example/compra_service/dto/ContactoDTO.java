package com.example.compra_service.dto;

import com.example.compra_service.model.Contacto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactoDTO {
    private Long id;
    private String nombre;
    private String email;
    private String asunto;
    private String mensaje;
    private String fecha;

    public Contacto toModel() {
        return new Contacto(id, nombre, email, asunto, mensaje, fecha);
    }

    public static ContactoDTO fromModel(Contacto c) {
        if (c == null) return null;
        return new ContactoDTO(c.getId(), c.getNombre(), c.getEmail(),
                c.getAsunto(), c.getMensaje(), c.getFecha());
    }
}
