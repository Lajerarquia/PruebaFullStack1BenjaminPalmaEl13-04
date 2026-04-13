package com.BenjaminPalma.FixNow.dto;

import java.time.LocalDateTime;

import com.BenjaminPalma.FixNow.model.EstadoIncidencia;
import com.BenjaminPalma.FixNow.model.Incidencia;
import com.BenjaminPalma.FixNow.model.PrioridadIncidencia;

public class IncidenciaResponseDTO {

    private int id;
    private String titulo;
    private String descripcion;
    private EstadoIncidencia estado;
    private PrioridadIncidencia prioridad;
    private String usuarioReportante;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaActualizacion;

    public static IncidenciaResponseDTO fromModel(Incidencia i) {
        IncidenciaResponseDTO dto = new IncidenciaResponseDTO();
        dto.id = i.getId();
        dto.titulo = i.getTitulo();
        dto.descripcion = i.getDescripcion();
        dto.estado = i.getEstado();
        dto.prioridad = i.getPrioridad();
        dto.usuarioReportante = i.getUsuarioReportante();
        dto.fechaRegistro = i.getFechaRegistro();
        dto.fechaActualizacion = i.getFechaActualizacion();
        return dto;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public EstadoIncidencia getEstado() { return estado; }
    public PrioridadIncidencia getPrioridad() { return prioridad; }
    public String getUsuarioReportante() { return usuarioReportante; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
}
