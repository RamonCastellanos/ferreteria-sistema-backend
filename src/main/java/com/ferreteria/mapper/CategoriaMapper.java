package com.ferreteria.mapper;

import com.ferreteria.dto.request.CategoriaRequest;
import com.ferreteria.dto.response.CategoriaResponse;
import com.ferreteria.model.Categoria;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoriaMapper {

    @Mapping(target = "idPadre", source = "padre.id")
    @Mapping(target = "nombrePadre", source = "padre.nombre")
    @Mapping(target = "subcategorias", ignore = true)
    CategoriaResponse toResponse(Categoria categoria);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "padre", ignore = true)
    @Mapping(target = "subcategorias", ignore = true)
    @Mapping(target = "productos", ignore = true)
    Categoria toEntity(CategoriaRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "padre", ignore = true)
    @Mapping(target = "subcategorias", ignore = true)
    @Mapping(target = "productos", ignore = true)
    void updateFromRequest(CategoriaRequest request, @MappingTarget Categoria categoria);
}
