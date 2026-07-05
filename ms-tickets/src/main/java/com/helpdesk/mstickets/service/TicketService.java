package com.helpdesk.mstickets.service;

import com.helpdesk.mstickets.entity.Ticket;
import com.helpdesk.mstickets.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public List<Ticket> listarTodos() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> buscarPorId(Long id) {
        return ticketRepository.findById(id);
    }

    public Ticket crear(Ticket ticket) {
        ticket.setFechaCreacion(LocalDateTime.now());
        if (ticket.getEstado() == null) {
            ticket.setEstado("ABIERTO");
        }
        return ticketRepository.save(ticket);
    }

    public Ticket actualizar(Long id, Ticket datos) {
        return ticketRepository.findById(id).map(ticket -> {
            ticket.setTitulo(datos.getTitulo());
            ticket.setDescripcion(datos.getDescripcion());
            ticket.setEstado(datos.getEstado());
            ticket.setIdUsuarioCreador(datos.getIdUsuarioCreador());
            return ticketRepository.save(ticket);
        }).orElseThrow(() -> new RuntimeException("Ticket no encontrado con id: " + id));
    }

    public void eliminar(Long id) {
        ticketRepository.deleteById(id);
    }
}