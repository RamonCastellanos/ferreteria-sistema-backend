package com.ferreteria.mapper;

import com.ferreteria.dto.request.MarcaRequest;
import com.ferreteria.dto.response.MarcaResponse;
import com.ferreteria.model.Marca;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MarcaMapper {

    MarcaResponse toResponse(Marca marca);

    @Mapping(target = "id", ignore = true)
    Marca toEntity(MarcaRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateFromRequest(MarcaRequest request, @MappingTarget Marca marca);
}
