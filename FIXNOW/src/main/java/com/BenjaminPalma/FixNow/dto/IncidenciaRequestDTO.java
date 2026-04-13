package com.BenjaminPalma.FixNow.dto;

import com.BenjaminPalma.FixNow.model.EstadoIncidencia;
import com.BenjaminPalma.FixNow.model.PrioridadIncidencia;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class IncidenciaRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 10, max = 500, message = "La descripción debe tener entre 10 y 500 caracteres")
    private String descripcion;

    @NotNull(message = "El estado es obligatorio. Valores: ABIERTA, EN_PROCESO, RESUELTA, CERRADA")
    private EstadoIncidencia estado;

    @NotNull(message = "La prioridad es obligatoria. Valores: BAJA, MEDIA, ALTA, CRITICA")
    private PrioridadIncidencia prioridad;

    @NotBlank(message = "El usuario reportante es obligatorio")
    @Size(min = 2, max = 50, message = "El usuario debe tener entre 2 y 50 caracteres")
    private String usuarioReportante;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public EstadoIncidencia getEstado() { return estado; }
    public void setEstado(EstadoIncidencia estado) { this.estado = estado; }

    public PrioridadIncidencia getPrioridad() { return prioridad; }
    public void setPrioridad(PrioridadIncidencia prioridad) { this.prioridad = prioridad; }

    public String getUsuarioReportante() { return usuarioReportante; }
    public void setUsuarioReportante(String usuarioReportante) { this.usuarioReportante = usuarioReportante; }
}
