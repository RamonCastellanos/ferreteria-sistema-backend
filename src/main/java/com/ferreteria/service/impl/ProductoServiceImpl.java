package com.ferreteria.service.impl;

import com.ferreteria.dto.request.ProductoRequest;
import com.ferreteria.dto.response.ProductoResponse;
import com.ferreteria.exception.*;
import com.ferreteria.mapper.ProductoMapper;
import com.ferreteria.model.*;
import com.ferreteria.repository.*;
import com.ferreteria.service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductoServiceImpl implements IProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;
    private final ProductoMapper productoMapper;

    @Override
    public ProductoResponse crear(ProductoRequest request) {
        if (productoRepository.existsBySku(request.getSku())) {
            throw new BusinessException("Ya existe un producto con el SKU: " + request.getSku());
        }
        if (request.getCodigoBarras() != null && productoRepository.existsByCodigoBarras(request.getCodigoBarras())) {
            throw new BusinessException("Ya existe un producto con ese código de barras");
        }

        Producto producto = productoMapper.toEntity(request);
        resolverRelaciones(producto, request);
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    @Override
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", id));

        if (!producto.getSku().equals(request.getSku()) && productoRepository.existsBySku(request.getSku())) {
            throw new BusinessException("Ya existe un producto con el SKU: " + request.getSku());
        }

        productoMapper.updateFromRequest(request, producto);
        resolverRelaciones(producto, request);
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponse buscarPorId(Long id) {
        return productoRepository.findById(id)
                .map(productoMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", id));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponse buscarPorSku(String sku) {
        return productoRepository.findBySku(sku)
                .map(productoMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con SKU " + sku + " no encontrado"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponse> buscarConFiltros(String nombre, Long idCategoria, Long idMarca, Boolean activo, Pageable pageable) {
        return productoRepository.buscarConFiltros(nombre, idCategoria, idMarca, activo, pageable)
                .map(productoMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarBajoStock() {
        return productoRepository.findProductosBajoStock()
                .stream().map(productoMapper::toResponse).toList();
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", id));
        producto.setActivo(false);
        productoRepository.save(producto);
    }

    private void resolverRelaciones(Producto producto, ProductoRequest request) {
        Categoria categoria = categoriaRepository.findById(request.getIdCategoria())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", request.getIdCategoria()));
        producto.setCategoria(categoria);

        if (request.getIdMarca() != null) {
            Marca marca = marcaRepository.findById(request.getIdMarca())
                    .orElseThrow(() -> new ResourceNotFoundException("Marca", request.getIdMarca()));
            producto.setMarca(marca);
        }
    }
}
