package com.ferreteria.service;

import com.ferreteria.dto.request.CategoriaRequest;
import com.ferreteria.dto.response.CategoriaResponse;

import java.util.List;

public interface ICategoriaService {
    CategoriaResponse crear(CategoriaRequest request);
    CategoriaResponse actualizar(Long id, CategoriaRequest request);
    CategoriaResponse buscarPorId(Long id);
    List<CategoriaResponse> listarTodas();
    List<CategoriaResponse> listarRaices();
    void eliminar(Long id);
}
