package com.ferreteria.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponse {
    private Long id;
    private String sku;
    private String codigoBarras;
    private String nombre;
    private String descripcion;
    private Long idCategoria;
    private String nombreCategoria;
    private Long idMarca;
    private String nombreMarca;
    private String unidadMedida;
    private BigDecimal pesoKg;
    private Integer stockActual;
    private Integer stockMinimo;
    private Integer stockMaximo;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private BigDecimal precioMayoreo;
    private String fotoUrl;
    private boolean activo;
    private boolean bajoStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
