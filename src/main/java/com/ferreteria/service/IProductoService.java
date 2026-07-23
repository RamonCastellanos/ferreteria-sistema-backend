package com.ferreteria.service;

import com.ferreteria.dto.request.ProductoRequest;
import com.ferreteria.dto.response.ProductoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IProductoService {
    ProductoResponse crear(ProductoRequest request);
    ProductoResponse actualizar(Long id, ProductoRequest request);
    ProductoResponse buscarPorId(Long id);
    ProductoResponse buscarPorSku(String sku);
    Page<ProductoResponse> buscarConFiltros(String nombre, Long idCategoria, Long idMarca, Boolean activo, Pageable pageable);
    List<ProductoResponse> listarBajoStock();
    void eliminar(Long id);
}
