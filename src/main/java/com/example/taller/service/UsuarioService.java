package com.example.taller.service;

import com.example.taller.dto.*;
import com.example.taller.model.Usuario;
import java.util.List;

public interface UsuarioService {
    UsuarioResponseDTO crearUsuario(UsuarioRequestDTO dto);
    List<Usuario> obtenerTodos();
    Usuario obtenerPorId(Long id);
    NombreCompletoDTO obtenerNombreCompleto(String nombre, String apellido);
}