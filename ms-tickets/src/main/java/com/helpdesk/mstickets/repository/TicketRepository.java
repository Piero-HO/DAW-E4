package com.helpdesk.mstickets.repository;

import com.helpdesk.mstickets.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByEstado(String estado);
    List<Ticket> findByIdUsuarioCreador(Long idUsuarioCreador);
}