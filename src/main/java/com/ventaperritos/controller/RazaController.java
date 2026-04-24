package com.ventaperritos.controller;

import com.ventaperritos.dto.ApiResponse;
import com.ventaperritos.model.Raza;
import com.ventaperritos.service.RazaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/razas")
public class RazaController {

    private final RazaService razaService;

    public RazaController(RazaService razaService) {
        this.razaService = razaService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Raza>>> listar() {
        return ResponseEntity.ok(ApiResponse.ok(razaService.listarTodas()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Raza>> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(razaService.buscarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Raza>> crear(@Valid @RequestBody Raza raza) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(razaService.crear(raza), "Raza creada correctamente"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Raza>> actualizar(@PathVariable Long id, @Valid @RequestBody Raza raza) {
        return ResponseEntity.ok(ApiResponse.ok(razaService.actualizar(id, raza), "Raza actualizada"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> eliminar(@PathVariable Long id) {
        String nombre = razaService.buscarPorId(id).getNombre();
        razaService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.ok("Raza '" + nombre + "' eliminada correctamente"));
    }
}
