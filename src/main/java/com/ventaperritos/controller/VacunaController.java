package com.ventaperritos.controller;

import com.ventaperritos.dto.ApiResponse;
import com.ventaperritos.model.Vacuna;
import com.ventaperritos.service.VacunaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vacunas")
public class VacunaController {

    private final VacunaService vacunaService;

    public VacunaController(VacunaService vacunaService) {
        this.vacunaService = vacunaService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Vacuna>>> listar() {
        return ResponseEntity.ok(ApiResponse.ok(vacunaService.listarTodas()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vacuna>> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(vacunaService.buscarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Vacuna>> crear(@Valid @RequestBody Vacuna vacuna) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(vacunaService.crear(vacuna), "Vacuna registrada"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> eliminar(@PathVariable Long id) {
        String nombre = vacunaService.buscarPorId(id).getNombre();
        vacunaService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.ok("Vacuna '" + nombre + "' eliminada"));
    }
}
