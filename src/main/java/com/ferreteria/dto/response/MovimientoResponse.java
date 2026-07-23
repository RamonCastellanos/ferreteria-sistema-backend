package com.ferreteria.dto.response;

import com.ferreteria.model.MovimientoInventario.TipoMovimiento;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoResponse {
    private Long id;
    private Long idProducto;
    private String nombreProducto;
    private String skuProducto;
    private TipoMovimiento tipoMovimiento;
    private Integer cantidad;
    private Integer stockAnterior;
    private Integer stockNuevo;
    private String motivo;
    private String nombreUsuario;
    private LocalDateTime createdAt;
}
