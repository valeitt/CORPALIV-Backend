package com.example.cliente_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.cliente_service.model.HistoriaImpacto;
import com.example.cliente_service.repository.HistoriaImpactoRepository;

@Service
public class HistoriaImpactoService {

    private final HistoriaImpactoRepository historiaRepository;

    public HistoriaImpactoService(HistoriaImpactoRepository historiaRepository) {
        this.historiaRepository = historiaRepository;
    }

    public HistoriaImpacto guardar(HistoriaImpacto historia) {
        return historiaRepository.save(historia);
    }

    public List<HistoriaImpacto> listar(String q) {
        if (q == null || q.isBlank()) return historiaRepository.findAll();
        String filtro = q.toLowerCase();
        return historiaRepository.findAll().stream()
                .filter(h -> contiene(h.getTitulo(), filtro) || contiene(h.getPersona(), filtro)
                        || contiene(h.getDescripcion(), filtro))
                .toList();
    }

    private boolean contiene(String texto, String filtro) {
        return texto != null && texto.toLowerCase().contains(filtro);
    }

    public Optional<HistoriaImpacto> obtener(Long id) {
        return historiaRepository.findById(id);
    }

    public HistoriaImpacto actualizar(Long id, HistoriaImpacto historia) {
        historia.setId(id);
        return historiaRepository.save(historia);
    }

    public void eliminar(Long id) {
        historiaRepository.deleteById(id);
    }
}
