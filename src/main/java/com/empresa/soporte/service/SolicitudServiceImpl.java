package com.empresa.soporte.service;

import com.empresa.soporte.dto.SolicitudRequest;
import com.empresa.soporte.dto.SolicitudResponse;
import com.empresa.soporte.exception.RecursoNoEncontradoException;
import com.empresa.soporte.model.Cliente;
import com.empresa.soporte.model.Solicitud;
import com.empresa.soporte.model.Tecnico;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    // Almacenamiento en memoria
    private final List<Solicitud> solicitudes = new ArrayList<>();

    // Contador para generar IDs únicos
    private Long contadorId = 1L;

    @Override
    public List<SolicitudResponse> listarSolicitudes() {
        List<SolicitudResponse> respuestas = new ArrayList<>();
        for (Solicitud solicitud : solicitudes) {
            respuestas.add(convertirAResponse(solicitud));
        }
        return respuestas;
    }

    @Override
    public SolicitudResponse buscarPorId(Long id) {
        Solicitud solicitud = encontrarSolicitudPorId(id);
        return convertirAResponse(solicitud);
    }

    @Override
    public SolicitudResponse registrarSolicitud(SolicitudRequest request) {
        // Construir el objeto Cliente
        Cliente cliente = new Cliente(contadorId, request.getNombreCliente(), request.getCorreoCliente());

        // Construir el objeto Tecnico
        Tecnico tecnico = new Tecnico(contadorId, request.getNombreTecnico());

        // Construir la Solicitud
        Solicitud nuevaSolicitud = new Solicitud(
                contadorId,
                request.getAsunto(),
                request.getDescripcion(),
                request.getEstado(),
                cliente,
                tecnico
        );

        solicitudes.add(nuevaSolicitud);
        contadorId++;

        return convertirAResponse(nuevaSolicitud);
    }

    @Override
    public SolicitudResponse actualizarSolicitud(Long id, SolicitudRequest request) {
        Solicitud solicitud = encontrarSolicitudPorId(id);

        // Actualizar los datos
        solicitud.setAsunto(request.getAsunto());
        solicitud.setDescripcion(request.getDescripcion());
        solicitud.setEstado(request.getEstado());

        solicitud.getCliente().setNombre(request.getNombreCliente());
        solicitud.getCliente().setCorreo(request.getCorreoCliente());

        solicitud.getTecnico().setNombre(request.getNombreTecnico());

        return convertirAResponse(solicitud);
    }

    @Override
    public void eliminarSolicitud(Long id) {
        Solicitud solicitud = encontrarSolicitudPorId(id);
        solicitudes.remove(solicitud);
    }

    // Método privado de apoyo: busca la solicitud o lanza excepción
    private Solicitud encontrarSolicitudPorId(Long id) {
        for (Solicitud solicitud : solicitudes) {
            if (solicitud.getId().equals(id)) {
                return solicitud;
            }
        }
        throw new RecursoNoEncontradoException("Solicitud con ID " + id + " no encontrada");
    }

    // Método privado de apoyo: convierte Solicitud a SolicitudResponse
    private SolicitudResponse convertirAResponse(Solicitud solicitud) {
        return new SolicitudResponse(
                solicitud.getId(),
                solicitud.getAsunto(),
                solicitud.getDescripcion(),
                solicitud.getEstado(),
                solicitud.getCliente().getNombre(),
                solicitud.getCliente().getCorreo(),
                solicitud.getTecnico().getNombre()
        );
    }
}
