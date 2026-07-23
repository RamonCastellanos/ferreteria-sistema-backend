package com.ferreteria.dto.response;

import com.ferreteria.model.Role;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String email;
    private Role rol;
    private boolean activo;
    private LocalDateTime createdAt;
}
