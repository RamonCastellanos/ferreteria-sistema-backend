package com.ferreteria.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarcaResponse {
    private Long id;
    private String nombre;
    private String paisOrigen;
    private boolean activo;
}
