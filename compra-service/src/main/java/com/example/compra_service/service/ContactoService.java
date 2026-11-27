package com.example.compra_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.compra_service.model.Contacto;
import com.example.compra_service.repository.ContactoRepository;

@Service
public class ContactoService {

    private final ContactoRepository repository;

    public ContactoService(ContactoRepository repository) {
        this.repository = repository;
    }

    public Contacto guardar(Contacto contacto) {
        contacto.setId(null);
        if (contacto.getFecha() == null || contacto.getFecha().isBlank()) {
            contacto.setFecha(LocalDateTime.now().toString());
        }
        return repository.save(contacto);
    }

    public List<Contacto> listar() {
        return repository.findAll();
    }
}
