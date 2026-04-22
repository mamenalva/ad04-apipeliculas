package com.mcan.apipeliculas.services;

import com.mcan.apipeliculas.dto.UsuarioCreateDTO;
import com.mcan.apipeliculas.dto.UsuarioDTO;
import com.mcan.apipeliculas.model.Pelicula;
import com.mcan.apipeliculas.model.Usuario;
import com.mcan.apipeliculas.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Convertir ENTITY -> DTO
    private UsuarioDTO toDTO(Usuario u) {

        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(u.getId());
        dto.setNombre(u.getNombre());
        dto.setEmail(u.getEmail());

        // 🎬 favoritas (ya son IDs)
        if (u.getFavoritas() != null) {
            dto.setFavoritasIds(u.getFavoritas());
        }

        return dto;
    }

    // Convertir DTO -> ENTITY (CREATE)
    private Usuario toEntity(UsuarioCreateDTO dto) {

        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setEmail(dto.getEmail());

        // contraseña
        u.setPassword(dto.getContraseña());

        // inicializamos listas
        u.setFavoritas(new ArrayList<>());

        return u;
    }

    // Listar todas los usuarios
    public List<UsuarioDTO> getAll() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Obtener un usuario por ID
    public UsuarioDTO getById(String id) {
        return usuarioRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    // Cear un nuevo usuario
    public UsuarioDTO create(UsuarioCreateDTO dto) {
        Usuario saved = usuarioRepository.save(toEntity(dto));
        return toDTO(saved);
    }

    // Actualizar un usuario existente
    public UsuarioDTO update(String id, UsuarioCreateDTO dto) {

        return usuarioRepository.findById(id)
                .map(u -> {
                    u.setNombre(dto.getNombre());
                    u.setEmail(dto.getEmail());
                    u.setPassword(dto.getContraseña());

                    return usuarioRepository.save(u);
                })
                .map(this::toDTO)
                .orElse(null);
    }

    // Borrar un usuario
    public void delete(String id) {
        usuarioRepository.deleteById(id);
    }
}