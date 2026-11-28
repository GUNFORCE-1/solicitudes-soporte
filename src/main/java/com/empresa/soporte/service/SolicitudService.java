package com.empresa.soporte.service;

import com.empresa.soporte.dto.SolicitudRequest;
import com.empresa.soporte.dto.SolicitudResponse;

import java.util.List;

public interface SolicitudService {

    List<SolicitudResponse> listarSolicitudes();

    SolicitudResponse buscarPorId(Long id);

    SolicitudResponse registrarSolicitud(SolicitudRequest request);

    SolicitudResponse actualizarSolicitud(Long id, SolicitudRequest request);

    void eliminarSolicitud(Long id);
}
