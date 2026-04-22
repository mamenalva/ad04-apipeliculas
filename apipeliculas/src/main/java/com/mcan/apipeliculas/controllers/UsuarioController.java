package com.mcan.apipeliculas.controller;

import com.mcan.apipeliculas.dto.UsuarioCreateDTO;
import com.mcan.apipeliculas.dto.UsuarioDTO;
import com.mcan.apipeliculas.model.Usuario;
import com.mcan.apipeliculas.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // 🔹 LISTAR TODOS
    @GetMapping
    public List<UsuarioDTO> getAll() {
        return usuarioService.getAll();
    }

    // 🔹 OBTENER POR ID
    @GetMapping("/{id}")
    public UsuarioDTO getById(@PathVariable String id) {
        return usuarioService.getById(id);
    }

    // 🔹 CREAR USUARIO
    @PostMapping
    public UsuarioDTO create(@RequestBody UsuarioCreateDTO dto) {
        return usuarioService.create(dto);
    }

    // 🔹 ACTUALIZAR
    @PutMapping("/{id}")
    public UsuarioDTO update(@PathVariable String id,
                             @RequestBody UsuarioCreateDTO dto) {
        return usuarioService.update(id, dto);
    }

    // 🔹 BORRAR
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        usuarioService.delete(id);
    }
}