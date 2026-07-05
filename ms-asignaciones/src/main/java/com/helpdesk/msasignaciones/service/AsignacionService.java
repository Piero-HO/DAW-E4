package com.helpdesk.msasignaciones.service;

import com.helpdesk.msasignaciones.dto.UsuarioDTO;
import com.helpdesk.msasignaciones.entity.Asignacion;
import com.helpdesk.msasignaciones.repository.AsignacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AsignacionService {

    @Autowired
    private AsignacionRepository asignacionRepository;

    @Autowired
    private UsuarioClientService usuarioClientService;

    public List<Asignacion> listarTodos() {
        return asignacionRepository.findAll();
    }

    public Optional<Asignacion> buscarPorId(Long id) {
        return asignacionRepository.findById(id);
    }

    public Asignacion crear(Asignacion asignacion) {
        // Llamada protegida por Circuit Breaker (desde otra clase, así el proxy AOP sí intercepta)
        UsuarioDTO agente = usuarioClientService.validarAgente(asignacion.getIdAgente());

        asignacion.setFechaAsignacion(LocalDateTime.now());
        if (asignacion.getEstado() == null) {
            asignacion.setEstado("PENDIENTE");
        }
        return asignacionRepository.save(asignacion);
    }

    public Asignacion actualizar(Long id, Asignacion datos) {
        return asignacionRepository.findById(id).map(asignacion -> {
            asignacion.setIdTicket(datos.getIdTicket());
            asignacion.setIdAgente(datos.getIdAgente());
            asignacion.setEstado(datos.getEstado());
            return asignacionRepository.save(asignacion);
        }).orElseThrow(() -> new RuntimeException("Asignacion no encontrada con id: " + id));
    }

    public void eliminar(Long id) {
        asignacionRepository.deleteById(id);
    }
}