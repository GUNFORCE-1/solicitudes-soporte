package com.empresa.soporte.controller;

import com.empresa.soporte.dto.SolicitudRequest;
import com.empresa.soporte.dto.SolicitudResponse;
import com.empresa.soporte.service.SolicitudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudService solicitudService;

    public SolicitudController(SolicitudService solicitudService) {
        this.solicitudService = solicitudService;
    }

    // GET /api/solicitudes — Listar todas las solicitudes
    @GetMapping
    public ResponseEntity<List<SolicitudResponse>> listar() {
        List<SolicitudResponse> solicitudes = solicitudService.listarSolicitudes();
        return ResponseEntity.ok(solicitudes);
    }

    // GET /api/solicitudes/{id} — Consultar por ID
    @GetMapping("/{id}")
    public ResponseEntity<SolicitudResponse> buscarPorId(@PathVariable Long id) {
        SolicitudResponse solicitud = solicitudService.buscarPorId(id);
        return ResponseEntity.ok(solicitud);
    }

    // POST /api/solicitudes — Registrar nueva solicitud
    @PostMapping
    public ResponseEntity<SolicitudResponse> registrar(@Valid @RequestBody SolicitudRequest request) {
        SolicitudResponse nueva = solicitudService.registrarSolicitud(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // PUT /api/solicitudes/{id} — Actualizar solicitud existente
    @PutMapping("/{id}")
    public ResponseEntity<SolicitudResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudRequest request) {
        SolicitudResponse actualizada = solicitudService.actualizarSolicitud(id, request);
        return ResponseEntity.ok(actualizada);
    }

    // DELETE /api/solicitudes/{id} — Eliminar solicitud
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        solicitudService.eliminarSolicitud(id);
        return ResponseEntity.noContent().build();
    }
}
