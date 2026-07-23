package com.ferreteria.service;

import com.ferreteria.dto.request.MovimientoRequest;
import com.ferreteria.dto.response.MovimientoResponse;
import com.ferreteria.model.MovimientoInventario.TipoMovimiento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;

public interface IMovimientoService {
    MovimientoResponse registrar(MovimientoRequest request);
    Page<MovimientoResponse> buscarConFiltros(Long idProducto, TipoMovimiento tipo, LocalDateTime desde, LocalDateTime hasta, Pageable pageable);
}
