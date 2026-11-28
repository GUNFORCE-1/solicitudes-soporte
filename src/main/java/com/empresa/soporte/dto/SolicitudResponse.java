package com.empresa.soporte.dto;

public class SolicitudResponse {

    private Long id;
    private String asunto;
    private String descripcion;
    private String estado;

    // Datos del cliente
    private String nombreCliente;
    private String correoCliente;

    // Datos del técnico
    private String nombreTecnico;

    public SolicitudResponse() {
    }

    public SolicitudResponse(Long id, String asunto, String descripcion, String estado,
                              String nombreCliente, String correoCliente, String nombreTecnico) {
        this.id = id;
        this.asunto = asunto;
        this.descripcion = descripcion;
        this.estado = estado;
        this.nombreCliente = nombreCliente;
        this.correoCliente = correoCliente;
        this.nombreTecnico = nombreTecnico;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }

    public String getNombreTecnico() {
        return nombreTecnico;
    }

    public void setNombreTecnico(String nombreTecnico) {
        this.nombreTecnico = nombreTecnico;
    }
}
