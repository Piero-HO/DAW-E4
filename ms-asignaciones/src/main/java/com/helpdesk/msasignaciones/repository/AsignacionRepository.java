package com.helpdesk.msasignaciones.repository;

import com.helpdesk.msasignaciones.entity.Asignacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsignacionRepository extends JpaRepository<Asignacion, Long> {
    List<Asignacion> findByIdAgente(Long idAgente);
    List<Asignacion> findByIdTicket(Long idTicket);
    List<Asignacion> findByEstado(String estado);
}