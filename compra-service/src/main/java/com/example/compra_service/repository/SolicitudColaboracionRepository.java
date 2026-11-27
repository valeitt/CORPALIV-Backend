package com.example.compra_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.compra_service.model.SolicitudColaboracion;

@Repository
public interface SolicitudColaboracionRepository extends JpaRepository<SolicitudColaboracion, Long> {
}
