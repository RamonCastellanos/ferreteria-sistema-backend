package com.ferreteria.service.impl;

import com.ferreteria.dto.request.MarcaRequest;
import com.ferreteria.dto.response.MarcaResponse;
import com.ferreteria.exception.*;
import com.ferreteria.mapper.MarcaMapper;
import com.ferreteria.model.Marca;
import com.ferreteria.repository.MarcaRepository;
import com.ferreteria.service.IMarcaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MarcaServiceImpl implements IMarcaService {

    private final MarcaRepository marcaRepository;
    private final MarcaMapper marcaMapper;

    @Override
    public MarcaResponse crear(MarcaRequest request) {
        if (marcaRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("Ya existe una marca con ese nombre");
        }
        return marcaMapper.toResponse(marcaRepository.save(marcaMapper.toEntity(request)));
    }

    @Override
    public MarcaResponse actualizar(Long id, MarcaRequest request) {
        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Marca", id));
        marcaMapper.updateFromRequest(request, marca);
        return marcaMapper.toResponse(marcaRepository.save(marca));
    }

    @Override
    @Transactional(readOnly = true)
    public MarcaResponse buscarPorId(Long id) {
        return marcaRepository.findById(id)
                .map(marcaMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Marca", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarcaResponse> listarActivas() {
        return marcaRepository.findByActivoTrue().stream().map(marcaMapper::toResponse).toList();
    }

    @Override
    public void eliminar(Long id) {
        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Marca", id));
        marca.setActivo(false);
        marcaRepository.save(marca);
    }
}
