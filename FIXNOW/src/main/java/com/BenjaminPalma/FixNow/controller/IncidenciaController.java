package com.BenjaminPalma.FixNow.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.BenjaminPalma.FixNow.dto.IncidenciaRequestDTO;
import com.BenjaminPalma.FixNow.dto.IncidenciaResponseDTO;
import com.BenjaminPalma.FixNow.model.EstadoIncidencia;
import com.BenjaminPalma.FixNow.model.PrioridadIncidencia;
import com.BenjaminPalma.FixNow.service.IncidenciaService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/incidencias")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    public IncidenciaController(IncidenciaService incidenciaService) {
        this.incidenciaService = incidenciaService;
    }

    // GET /api/v1/incidencias
    @GetMapping
    public ResponseEntity<?> getIncidencias() {
        List<IncidenciaResponseDTO> lista = incidenciaService.readAll();

        if (lista.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("No hay incidencias registradas");
        }

        return ResponseEntity.ok(lista);
    }

    // GET /api/v1/incidencias/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getIncidenciaById(@PathVariable int id) {
        return ResponseEntity.ok(incidenciaService.readById(id));
    }

    // POST /api/v1/incidencias
    @PostMapping
    public ResponseEntity<?> postIncidencia(@Valid @RequestBody IncidenciaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(incidenciaService.create(dto));
    }

    // PUT /api/v1/incidencias/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> putIncidencia(@PathVariable int id,
                                           @Valid @RequestBody IncidenciaRequestDTO dto) {
        return ResponseEntity.ok(incidenciaService.update(id, dto));
    }

    // DELETE /api/v1/incidencias/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteIncidencia(@PathVariable int id) {
        incidenciaService.delete(id);
        return ResponseEntity.ok("Incidencia eliminada correctamente");
    }

    // GET /api/v1/incidencias/buscar/estado?valor=ABIERTA
    @GetMapping("/buscar/estado")
    public ResponseEntity<?> getByEstado(@RequestParam EstadoIncidencia valor) {
        List<IncidenciaResponseDTO> lista = incidenciaService.filterByEstado(valor);

        if (lista.isEmpty()) {
            return ResponseEntity.status(404).body("No se encontraron incidencias con ese estado");
        }

        return ResponseEntity.ok(lista);
    }

    // GET /api/v1/incidencias/buscar/prioridad?valor=ALTA
    @GetMapping("/buscar/prioridad")
    public ResponseEntity<?> getByPrioridad(@RequestParam PrioridadIncidencia valor) {
        List<IncidenciaResponseDTO> lista = incidenciaService.filterByPrioridad(valor);

        if (lista.isEmpty()) {
            return ResponseEntity.status(404).body("No se encontraron incidencias con esa prioridad");
        }

        return ResponseEntity.ok(lista);
    }

    // GET /api/v1/incidencias/buscar/usuario?nombre=juan
    @GetMapping("/buscar/usuario")
    public ResponseEntity<?> getByUsuario(@RequestParam String nombre) {
        List<IncidenciaResponseDTO> lista = incidenciaService.searchByUsuario(nombre);

        if (lista.isEmpty()) {
            return ResponseEntity.status(404).body("No se encontraron incidencias para ese usuario");
        }

        return ResponseEntity.ok(lista);
    }

    // GET /api/v1/incidencias/ordenadas/prioridad
    @GetMapping("/ordenadas/prioridad")
    public ResponseEntity<?> getOrderedByPrioridad() {
        List<IncidenciaResponseDTO> lista = incidenciaService.orderByPrioridadDesc();

        if (lista.isEmpty()) {
            return ResponseEntity.status(404).body("No hay incidencias registradas");
        }

        return ResponseEntity.ok(lista);
    }
}
