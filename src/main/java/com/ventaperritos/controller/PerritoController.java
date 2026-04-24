package com.ventaperritos.controller;

import com.ventaperritos.dto.ApiResponse;
import com.ventaperritos.dto.EstadisticasResponse;
import com.ventaperritos.dto.PerritoRequest;
import com.ventaperritos.dto.VacunaAsignacionRequest;
import com.ventaperritos.model.Perrito;
import com.ventaperritos.model.PerritoVacuna;
import com.ventaperritos.service.PerritoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PerritoController {

    private final PerritoService perritoService;

    public PerritoController(PerritoService perritoService) {
        this.perritoService = perritoService;
    }

    @GetMapping("/perritos")
    public ResponseEntity<ApiResponse<List<Perrito>>> listar(
            @RequestParam(required = false) Long razaId,
            @RequestParam(required = false) Boolean disponible,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) Boolean vacunado,
            @RequestParam(required = false) Boolean pedigri,
            @RequestParam(required = false) BigDecimal precioMin,
            @RequestParam(required = false) BigDecimal precioMax) {
        return ResponseEntity.ok(ApiResponse.ok(
                perritoService.listarConFiltros(razaId, disponible, genero, vacunado, pedigri, precioMin, precioMax)));
    }

    @GetMapping("/perritos/{id}")
    public ResponseEntity<ApiResponse<Perrito>> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(perritoService.buscarPorId(id)));
    }

    @PostMapping("/perritos")
    public ResponseEntity<ApiResponse<Perrito>> crear(@Valid @RequestBody PerritoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(perritoService.crear(request), "Perrito registrado correctamente"));
    }

    @PutMapping("/perritos/{id}")
    public ResponseEntity<ApiResponse<Perrito>> actualizar(
            @PathVariable Long id, @RequestBody PerritoRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(perritoService.actualizar(id, request), "Perrito actualizado"));
    }

    @DeleteMapping("/perritos/{id}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> eliminar(@PathVariable Long id) {
        String mensaje = perritoService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.ok(Map.of("id", id, "mensaje", mensaje)));
    }

    @GetMapping("/perritos/{id}/vacunas")
    public ResponseEntity<ApiResponse<List<PerritoVacuna>>> listarVacunas(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(perritoService.listarVacunas(id)));
    }

    @PostMapping("/perritos/{id}/vacunas")
    public ResponseEntity<ApiResponse<PerritoVacuna>> asignarVacuna(
            @PathVariable Long id, @Valid @RequestBody VacunaAsignacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(perritoService.asignarVacuna(id, request), "Vacuna asignada correctamente"));
    }

    @DeleteMapping("/perritos/{id}/vacunas/{vacunaId}")
    public ResponseEntity<ApiResponse<Map<String, Object>>> removerVacuna(
            @PathVariable Long id, @PathVariable Long vacunaId) {
        perritoService.removerVacuna(id, vacunaId);
        return ResponseEntity.ok(ApiResponse.ok(Map.of("perritoId", id, "vacunaId", vacunaId, "mensaje", "Vacuna removida")));
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<ApiResponse<EstadisticasResponse>> estadisticas() {
        return ResponseEntity.ok(ApiResponse.ok(perritoService.obtenerEstadisticas()));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> health() {
        return ResponseEntity.ok(ApiResponse.ok(Map.of(
                "aplicacion", "API Venta de Perritos 🐶",
                "version", "1.0.0",
                "estado", "Funcionando"
        ), "API funcionando correctamente"));
    }
}
