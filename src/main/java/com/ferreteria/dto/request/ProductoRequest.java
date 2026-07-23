package com.ferreteria.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductoRequest {

    @NotBlank(message = "El SKU es obligatorio")
    @Size(max = 50)
    private String sku;

    @Size(max = 50)
    private String codigoBarras;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 200)
    private String nombre;

    private String descripcion;

    @NotNull(message = "La categoría es obligatoria")
    private Long idCategoria;

    private Long idMarca;

    @Size(max = 30)
    private String unidadMedida;

    @DecimalMin("0.0")
    private BigDecimal pesoKg;

    @Min(0)
    private Integer stockActual = 0;

    @Min(0)
    private Integer stockMinimo = 0;

    @Min(0)
    private Integer stockMaximo;

    @DecimalMin("0.0")
    private BigDecimal precioCompra;

    @NotNull(message = "El precio de venta es obligatorio")
    @DecimalMin("0.01")
    private BigDecimal precioVenta;

    @DecimalMin("0.0")
    private BigDecimal precioMayoreo;

    private String fotoUrl;

    private boolean activo = true;
}
