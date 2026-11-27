package com.example.cliente_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cliente_service.model.HistoriaImpacto;

@Repository
public interface HistoriaImpactoRepository extends JpaRepository<HistoriaImpacto, Long> {
}
