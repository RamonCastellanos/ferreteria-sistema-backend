package com.ferreteria.service;

import com.ferreteria.dto.request.UsuarioRequest;
import com.ferreteria.dto.response.UsuarioResponse;

import java.util.List;

public interface IUsuarioService {
    UsuarioResponse crear(UsuarioRequest request);
    UsuarioResponse actualizar(Long id, UsuarioRequest request);
    UsuarioResponse buscarPorId(Long id);
    List<UsuarioResponse> listarTodos();
    void eliminar(Long id);
}
