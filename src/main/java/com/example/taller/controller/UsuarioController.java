package com.example.taller.controller;

import com.example.taller.dto.*;
import com.example.taller.model.Usuario;
import com.example.taller.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // 1. Crear usuario - requiere autenticación
    @PostMapping("/usuarios")
    public ResponseEntity<UsuarioResponseDTO> crearUsuario(@RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.ok(usuarioService.crearUsuario(dto));
    }

    // 2. Obtener todos - sin autenticación
    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> obtenerTodos() {
        return ResponseEntity.ok(usuarioService.obtenerTodos());
    }

    // 3. Obtener por ID - con autenticación
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    // 4. Params - sin autenticación
    @GetMapping("/params")
    public ResponseEntity<NombreCompletoDTO> obtenerParams(
            @RequestParam String nombre,
            @RequestParam String apellido) {
        return ResponseEntity.ok(usuarioService.obtenerNombreCompleto(nombre, apellido));
    }
}