package com.helpdesk.msasignaciones.service;

import com.helpdesk.msasignaciones.client.UsuarioClient;
import com.helpdesk.msasignaciones.dto.UsuarioDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioClientService {

    @Autowired
    private UsuarioClient usuarioClient;

    @CircuitBreaker(name = "usuariosCB", fallbackMethod = "obtenerUsuarioFallback")
    @Retry(name = "usuariosRetry")
    public UsuarioDTO validarAgente(Long idAgente) {
        return usuarioClient.obtenerUsuarioPorId(idAgente);
    }

    public UsuarioDTO obtenerUsuarioFallback(Long idAgente, Throwable t) {
        UsuarioDTO fallback = new UsuarioDTO();
        fallback.setId(idAgente);
        fallback.setNombre("AGENTE NO VERIFICADO (servicio de usuarios no disponible)");
        fallback.setEmail("desconocido");
        fallback.setRol("DESCONOCIDO");
        return fallback;
    }
}