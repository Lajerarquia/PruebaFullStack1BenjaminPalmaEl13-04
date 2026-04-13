package com.BenjaminPalma.FixNow.repository;

import org.springframework.stereotype.Repository;

import com.BenjaminPalma.FixNow.model.EstadoIncidencia;
import com.BenjaminPalma.FixNow.model.Incidencia;
import com.BenjaminPalma.FixNow.model.PrioridadIncidencia;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class IncidenciaRepository {

    private final List<Incidencia> incidencias = new ArrayList<>();

    public List<Incidencia> findAll() {
        return incidencias;
    }

    public Optional<Incidencia> findById(int id) {
        return incidencias.stream()
                .filter(i -> i.getId() == id)
                .findFirst();
    }

    public Incidencia save(Incidencia incidencia) {
        incidencias.add(incidencia);
        return incidencia;
    }

    public boolean deleteById(int id) {
        return incidencias.removeIf(i -> i.getId() == id);
    }

    public boolean existsById(int id) {
        return incidencias.stream().anyMatch(i -> i.getId() == id);
    }

    public List<Incidencia> findByEstado(EstadoIncidencia estado) {
        return incidencias.stream()
                .filter(i -> i.getEstado() == estado)
                .collect(Collectors.toList());
    }

    public List<Incidencia> findByPrioridad(PrioridadIncidencia prioridad) {
        return incidencias.stream()
                .filter(i -> i.getPrioridad() == prioridad)
                .collect(Collectors.toList());
    }

    public List<Incidencia> findAllOrderByPrioridadDesc() {
        return incidencias.stream()
                .sorted(Comparator.comparing(
                        (Incidencia i) -> i.getPrioridad().ordinal()).reversed())
                .collect(Collectors.toList());
    }

    public List<Incidencia> findByUsuario(String usuario) {
        return incidencias.stream()
                .filter(i -> i.getUsuarioReportante()
                        .toLowerCase().contains(usuario.toLowerCase()))
                .collect(Collectors.toList());
    }
}
