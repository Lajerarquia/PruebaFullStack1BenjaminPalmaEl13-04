package com.BenjaminPalma.FixNow.service;

import org.springframework.stereotype.Service;

import com.BenjaminPalma.FixNow.dto.IncidenciaRequestDTO;
import com.BenjaminPalma.FixNow.dto.IncidenciaResponseDTO;
import com.BenjaminPalma.FixNow.exception.IncidenciaNotFoundException;
import com.BenjaminPalma.FixNow.model.EstadoIncidencia;
import com.BenjaminPalma.FixNow.model.Incidencia;
import com.BenjaminPalma.FixNow.model.PrioridadIncidencia;
import com.BenjaminPalma.FixNow.repository.IncidenciaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class IncidenciaService {

    private final IncidenciaRepository repository;

    public IncidenciaService(IncidenciaRepository repository) {
        this.repository = repository;
    }

    public List<IncidenciaResponseDTO> readAll() {
        return repository.findAll().stream()
                .map(IncidenciaResponseDTO::fromModel)
                .collect(Collectors.toList());
    }

    public IncidenciaResponseDTO readById(int id) {
        Incidencia incidencia = repository.findById(id)
                .orElseThrow(() -> new IncidenciaNotFoundException(id));
        return IncidenciaResponseDTO.fromModel(incidencia);
    }

    public IncidenciaResponseDTO create(IncidenciaRequestDTO dto) {
        Incidencia incidencia = new Incidencia(
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getEstado(),
                dto.getPrioridad(),
                dto.getUsuarioReportante()
        );
        return IncidenciaResponseDTO.fromModel(repository.save(incidencia));
    }

    public IncidenciaResponseDTO update(int id, IncidenciaRequestDTO dto) {
        Incidencia incidencia = repository.findById(id)
                .orElseThrow(() -> new IncidenciaNotFoundException(id));

        incidencia.setTitulo(dto.getTitulo());
        incidencia.setDescripcion(dto.getDescripcion());
        incidencia.setEstado(dto.getEstado());
        incidencia.setPrioridad(dto.getPrioridad());
        incidencia.setUsuarioReportante(dto.getUsuarioReportante());
        incidencia.setFechaActualizacion(LocalDateTime.now());

        return IncidenciaResponseDTO.fromModel(incidencia);
    }

    public void delete(int id) {
        if (!repository.existsById(id)) {
            throw new IncidenciaNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public List<IncidenciaResponseDTO> filterByEstado(EstadoIncidencia estado) {
        return repository.findByEstado(estado).stream()
                .map(IncidenciaResponseDTO::fromModel)
                .collect(Collectors.toList());
    }

    public List<IncidenciaResponseDTO> filterByPrioridad(PrioridadIncidencia prioridad) {
        return repository.findByPrioridad(prioridad).stream()
                .map(IncidenciaResponseDTO::fromModel)
                .collect(Collectors.toList());
    }

    public List<IncidenciaResponseDTO> orderByPrioridadDesc() {
        return repository.findAllOrderByPrioridadDesc().stream()
                .map(IncidenciaResponseDTO::fromModel)
                .collect(Collectors.toList());
    }

    public List<IncidenciaResponseDTO> searchByUsuario(String usuario) {
        return repository.findByUsuario(usuario).stream()
                .map(IncidenciaResponseDTO::fromModel)
                .collect(Collectors.toList());
    }
}
