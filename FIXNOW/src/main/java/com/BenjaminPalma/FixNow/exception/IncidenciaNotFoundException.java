package com.BenjaminPalma.FixNow.exception;

public class IncidenciaNotFoundException extends RuntimeException {
    public IncidenciaNotFoundException(int id) {
        super("No se encontró la incidencia con ID: " + id);
    }
}
