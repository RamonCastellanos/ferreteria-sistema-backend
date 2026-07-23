package com.ferreteria.service;

import com.ferreteria.dto.request.MarcaRequest;
import com.ferreteria.dto.response.MarcaResponse;

import java.util.List;

public interface IMarcaService {
    MarcaResponse crear(MarcaRequest request);
    MarcaResponse actualizar(Long id, MarcaRequest request);
    MarcaResponse buscarPorId(Long id);
    List<MarcaResponse> listarActivas();
    void eliminar(Long id);
}
