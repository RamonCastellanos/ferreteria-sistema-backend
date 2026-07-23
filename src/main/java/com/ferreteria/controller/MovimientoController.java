package com.ferreteria.controller;

import com.ferreteria.dto.request.MovimientoRequest;
import com.ferreteria.dto.response.ApiResponse;
import com.ferreteria.dto.response.MovimientoResponse;
import com.ferreteria.model.MovimientoInventario.TipoMovimiento;
import com.ferreteria.service.IMovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final IMovimientoService movimientoService;

    @PostMapping
    public ResponseEntity<ApiResponse<MovimientoResponse>> registrar(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Movimiento registrado", movimientoService.registrar(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<MovimientoResponse>>> buscar(
            @RequestParam(required = false) Long idProducto,
            @RequestParam(required = false) TipoMovimiento tipo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return ResponseEntity.ok(ApiResponse.ok(
                movimientoService.buscarConFiltros(idProducto, tipo, desde, hasta, pageable)));
    }
}
