package com.ferreteria.dto.request;

import com.ferreteria.model.MovimientoInventario.TipoMovimiento;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MovimientoRequest {

    @NotNull(message = "El producto es obligatorio")
    private Long idProducto;

    @NotNull(message = "El tipo de movimiento es obligatorio")
    private TipoMovimiento tipoMovimiento;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;

    @Size(max = 255)
    private String motivo;
}
