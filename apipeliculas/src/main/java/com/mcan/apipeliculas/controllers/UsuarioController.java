package com.mcan.apipeliculas.controller;

import com.mcan.apipeliculas.dto.UsuarioCreateDTO;
import com.mcan.apipeliculas.dto.UsuarioDTO;
import com.mcan.apipeliculas.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Listar todas los usuarios
    @GetMapping
    public List<UsuarioDTO> getAll() {
        return usuarioService.getAll();
    }

    // Obtener un usuario por ID
    @GetMapping("/{id}")
    public UsuarioDTO getById(@PathVariable String id) {
        return usuarioService.getById(id);
    }

    // Crear un nuevo usuario
    @PostMapping
    public UsuarioDTO create(@RequestBody UsuarioCreateDTO dto) {
        return usuarioService.create(dto);
    }

    // Actualizar un usuario existente
    @PutMapping("/{id}")
    public UsuarioDTO update(@PathVariable String id,
                             @RequestBody UsuarioCreateDTO dto) {
        return usuarioService.update(id, dto);
    }

    // Borrar un usuario
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        usuarioService.delete(id);
    }
}