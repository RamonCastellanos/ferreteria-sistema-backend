package com.ferreteria.controller;

import com.ferreteria.dto.request.MarcaRequest;
import com.ferreteria.dto.response.ApiResponse;
import com.ferreteria.dto.response.MarcaResponse;
import com.ferreteria.service.IMarcaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
@RequiredArgsConstructor
public class MarcaController {

    private final IMarcaService marcaService;

    @PostMapping
    public ResponseEntity<ApiResponse<MarcaResponse>> crear(@Valid @RequestBody MarcaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Marca creada", marcaService.crear(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MarcaResponse>> actualizar(
            @PathVariable Long id, @Valid @RequestBody MarcaRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Marca actualizada", marcaService.actualizar(id, request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MarcaResponse>> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(marcaService.buscarPorId(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MarcaResponse>>> listarActivas() {
        return ResponseEntity.ok(ApiResponse.ok(marcaService.listarActivas()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        marcaService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.ok("Marca desactivada", null));
    }
}
