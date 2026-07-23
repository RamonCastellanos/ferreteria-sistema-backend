package com.ferreteria.mapper;

import com.ferreteria.dto.response.UsuarioResponse;
import com.ferreteria.model.Usuario;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UsuarioMapper {

    UsuarioResponse toResponse(Usuario usuario);
}
