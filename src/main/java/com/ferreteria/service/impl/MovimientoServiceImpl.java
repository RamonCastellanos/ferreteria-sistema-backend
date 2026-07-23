package com.ferreteria.service.impl;

import com.ferreteria.dto.request.MovimientoRequest;
import com.ferreteria.dto.response.MovimientoResponse;
import com.ferreteria.exception.*;
import com.ferreteria.model.*;
import com.ferreteria.model.MovimientoInventario.TipoMovimiento;
import com.ferreteria.repository.*;
import com.ferreteria.service.IMovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class MovimientoServiceImpl implements IMovimientoService {

    private final MovimientoInventarioRepository movimientoRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    public MovimientoResponse registrar(MovimientoRequest request) {
        Producto producto = productoRepository.findById(request.getIdProducto())
                .orElseThrow(() -> new ResourceNotFoundException("Producto", request.getIdProducto()));

        int stockAnterior = producto.getStockActual();
        int stockNuevo;

        switch (request.getTipoMovimiento()) {
            case ENTRADA -> stockNuevo = stockAnterior + request.getCantidad();
            case SALIDA -> {
                if (stockAnterior < request.getCantidad()) {
                    throw new BusinessException("Stock insuficiente. Stock actual: " + stockAnterior);
                }
                stockNuevo = stockAnterior - request.getCantidad();
            }
            case AJUSTE -> stockNuevo = request.getCantidad();
            default -> throw new BusinessException("Tipo de movimiento no válido");
        }

        producto.setStockActual(stockNuevo);
        productoRepository.save(producto);

        String emailActual = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario usuario = usuarioRepository.findByEmail(emailActual).orElse(null);

        MovimientoInventario movimiento = MovimientoInventario.builder()
                .producto(producto)
                .tipoMovimiento(request.getTipoMovimiento())
                .cantidad(request.getCantidad())
                .stockAnterior(stockAnterior)
                .stockNuevo(stockNuevo)
                .motivo(request.getMotivo())
                .usuario(usuario)
                .build();

        MovimientoInventario saved = movimientoRepository.save(movimiento);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MovimientoResponse> buscarConFiltros(Long idProducto, TipoMovimiento tipo,
                                                     LocalDateTime desde, LocalDateTime hasta, Pageable pageable) {
        // Crear un Pageable sin sorting para evitar conflictos con native query
        Pageable pageableNoSort = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize());
        return movimientoRepository.buscarConFiltros(
                        idProducto,
                        tipo != null ? tipo.name() : null,
                        desde, hasta,
                        pageableNoSort)
                .map(this::toResponse);
    }

    private MovimientoResponse toResponse(MovimientoInventario m) {
        return MovimientoResponse.builder()
                .id(m.getId())
                .idProducto(m.getProducto().getId())
                .nombreProducto(m.getProducto().getNombre())
                .skuProducto(m.getProducto().getSku())
                .tipoMovimiento(m.getTipoMovimiento())
                .cantidad(m.getCantidad())
                .stockAnterior(m.getStockAnterior())
                .stockNuevo(m.getStockNuevo())
                .motivo(m.getMotivo())
                .nombreUsuario(m.getUsuario() != null ? m.getUsuario().getNombre() : "Sistema")
                .createdAt(m.getCreatedAt())
                .build();
    }
}
