package com.helpdesk.msasignaciones.controller;

import com.helpdesk.msasignaciones.entity.Asignacion;
import com.helpdesk.msasignaciones.service.AsignacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaciones")
public class AsignacionController {

    @Autowired
    private AsignacionService asignacionService;

    @Value("${mensaje.bienvenida}")
    private String mensajeBienvenida;

    @GetMapping("/bienvenida")
    public String bienvenida() {
        return mensajeBienvenida;
    }

    @GetMapping
    public List<Asignacion> listar() {
        return asignacionService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asignacion> buscar(@PathVariable Long id) {
        return asignacionService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Asignacion crear(@RequestBody Asignacion asignacion) {
        return asignacionService.crear(asignacion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asignacion> actualizar(@PathVariable Long id, @RequestBody Asignacion asignacion) {
        try {
            return ResponseEntity.ok(asignacionService.actualizar(id, asignacion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        asignacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Autowired
    private com.helpdesk.msasignaciones.client.UsuarioClient usuarioClient;

    // Endpoint que muestra la asignación junto con los datos del agente (via Feign)
    @GetMapping("/{id}/detalle-agente")
    public com.helpdesk.msasignaciones.dto.UsuarioDTO obtenerAgenteDeAsignacion(@PathVariable Long id) {
        Asignacion asignacion = asignacionService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Asignacion no encontrada"));
        return usuarioClient.obtenerUsuarioPorId(asignacion.getIdAgente());
    }
}