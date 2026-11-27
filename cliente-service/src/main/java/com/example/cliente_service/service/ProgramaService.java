package com.example.cliente_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.cliente_service.model.Programa;
import com.example.cliente_service.repository.ProgramaRepository;

@Service
public class ProgramaService {

    private final ProgramaRepository programaRepository;

    public ProgramaService(ProgramaRepository programaRepository) {
        this.programaRepository = programaRepository;
    }

    public Programa guardar(Programa programa) {
        return programaRepository.save(programa);
    }

    public List<Programa> listar(String q) {
        if (q == null || q.isBlank()) return programaRepository.findAll();
        String filtro = q.toLowerCase();
        return programaRepository.findAll().stream()
                .filter(p -> contiene(p.getTitulo(), filtro) || contiene(p.getDescripcion(), filtro)
                        || contiene(p.getCategoria(), filtro))
                .toList();
    }

    private boolean contiene(String texto, String filtro) {
        return texto != null && texto.toLowerCase().contains(filtro);
    }

    public Optional<Programa> obtener(Long id) {
        return programaRepository.findById(id);
    }

    public Programa actualizar(Long id, Programa programa) {
        programa.setId(id);
        return programaRepository.save(programa);
    }

    public void eliminar(Long id) {
        programaRepository.deleteById(id);
    }
}
