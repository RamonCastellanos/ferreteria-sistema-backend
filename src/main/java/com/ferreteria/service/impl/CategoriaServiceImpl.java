package com.ferreteria.service.impl;

import com.ferreteria.dto.request.CategoriaRequest;
import com.ferreteria.dto.response.CategoriaResponse;
import com.ferreteria.exception.*;
import com.ferreteria.mapper.CategoriaMapper;
import com.ferreteria.model.Categoria;
import com.ferreteria.repository.CategoriaRepository;
import com.ferreteria.service.ICategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoriaServiceImpl implements ICategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    public CategoriaResponse crear(CategoriaRequest request) {
        Categoria categoria = categoriaMapper.toEntity(request);
        if (request.getIdPadre() != null) {
            Categoria padre = categoriaRepository.findById(request.getIdPadre())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría padre", request.getIdPadre()));
            categoria.setPadre(padre);
        }
        return categoriaMapper.toResponse(categoriaRepository.save(categoria));
    }

    @Override
    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
        categoriaMapper.updateFromRequest(request, categoria);
        if (request.getIdPadre() != null) {
            if (request.getIdPadre().equals(id)) {
                throw new BusinessException("Una categoría no puede ser su propio padre");
            }
            Categoria padre = categoriaRepository.findById(request.getIdPadre())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría padre", request.getIdPadre()));
            categoria.setPadre(padre);
        } else {
            categoria.setPadre(null);
        }
        return categoriaMapper.toResponse(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponse buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .map(c -> {
                    CategoriaResponse r = categoriaMapper.toResponse(c);
                    r.setSubcategorias(c.getSubcategorias().stream()
                            .map(categoriaMapper::toResponse).collect(Collectors.toList()));
                    return r;
                })
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponse> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(categoriaMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponse> listarRaices() {
        return categoriaRepository.findRaices().stream()
                .map(c -> {
                    CategoriaResponse r = categoriaMapper.toResponse(c);
                    r.setSubcategorias(c.getSubcategorias().stream()
                            .map(categoriaMapper::toResponse).collect(Collectors.toList()));
                    return r;
                }).toList();
    }

    @Override
    public void eliminar(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", id));
        categoria.setActivo(false);
        categoriaRepository.save(categoria);
    }
}
