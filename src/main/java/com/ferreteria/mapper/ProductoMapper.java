package com.ferreteria.mapper;

import com.ferreteria.dto.request.ProductoRequest;
import com.ferreteria.dto.response.ProductoResponse;
import com.ferreteria.model.Producto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductoMapper {

    @Mapping(target = "idCategoria", source = "categoria.id")
    @Mapping(target = "nombreCategoria", source = "categoria.nombre")
    @Mapping(target = "idMarca", source = "marca.id")
    @Mapping(target = "nombreMarca", source = "marca.nombre")
    @Mapping(target = "bajoStock", expression = "java(producto.getStockActual() <= producto.getStockMinimo())")
    ProductoResponse toResponse(Producto producto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "compatibilidades", ignore = true)
    Producto toEntity(ProductoRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "compatibilidades", ignore = true)
    void updateFromRequest(ProductoRequest request, @MappingTarget Producto producto);
}
