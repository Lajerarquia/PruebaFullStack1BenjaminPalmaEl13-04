package com.BenjaminPalma.FixNow.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class Incidencia {

    private static final AtomicInteger contador = new AtomicInteger(1);

    private int id;
    private String titulo;
    private String descripcion;
    private EstadoIncidencia estado;
    private PrioridadIncidencia prioridad;
    private String usuarioReportante;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaActualizacion;

    public Incidencia(String titulo, String descripcion, EstadoIncidencia estado,
                    PrioridadIncidencia prioridad, String usuarioReportante) {
        this.id = contador.getAndIncrement();
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.usuarioReportante = usuarioReportante;
        this.fechaRegistro = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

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

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}
