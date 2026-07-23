package com.ferreteria.dto.response;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaResponse {
    private Long id;
    private String nombre;
    private String descripcion;
    private Long idPadre;
    private String nombrePadre;
    private boolean activo;
    private List<CategoriaResponse> subcategorias;
}
