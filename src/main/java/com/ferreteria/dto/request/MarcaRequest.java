package com.ferreteria.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MarcaRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String nombre;

    @Size(max = 80)
    private String paisOrigen;

    private boolean activo = true;
}
