package com.mcan.apipeliculas.services;

import com.mcan.apipeliculas.dto.ComentarioDTO;
import com.mcan.apipeliculas.dto.PeliculaCreateDTO;
import com.mcan.apipeliculas.dto.PeliculaDTO;
import com.mcan.apipeliculas.dto.ValoracionDTO;
import com.mcan.apipeliculas.model.Comentario;
import com.mcan.apipeliculas.model.Pelicula;
import com.mcan.apipeliculas.model.Valoracion;
import com.mcan.apipeliculas.repositories.PeliculaRepository;
import com.mcan.apipeliculas.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Convertir ENTITY -> DTO
    private PeliculaDTO toDTO(Pelicula p) {

        PeliculaDTO dto = new PeliculaDTO();
        dto.setId(p.getId());
        dto.setTitulo(p.getTitulo());
        dto.setGenero(p.getGenero());

        // 💬 comentarios
        dto.setComentarios(
                p.getComentarios() == null
                        ? new ArrayList<>()
                        : p.getComentarios()
                        .stream()
                        .map(this::toComentarioDTO)
                        .toList()
        );

        // ⭐ valoraciones
        dto.setValoraciones(
                p.getValoraciones() == null
                        ? new ArrayList<>()
                        : p.getValoraciones()
                        .stream()
                        .map(this::toValoracionDTO)
                        .toList()
        );

        return dto;
    }

    // Convertir DTO -> ENTITY (CREATE)
    public Pelicula toEntity(PeliculaCreateDTO dto) {

        Pelicula p = new Pelicula();
        p.setTitulo(dto.getTitulo());
        p.setGenero(dto.getGenero());

        p.setComentarios(new ArrayList<>());
        p.setValoraciones(new ArrayList<>());

        return p;
    }

    // Listar todas las películas
    public List<PeliculaDTO> getAll() {
        return peliculaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Obtener una película por ID
    public PeliculaDTO getById(String id) {
        return peliculaRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    // Crear una nueva película
    public PeliculaDTO create(PeliculaCreateDTO dto) {
        Pelicula saved = peliculaRepository.save(toEntity(dto));
        return toDTO(saved);
    }

    // Convertir Comentario -> ComentarioDTO
    private ComentarioDTO toComentarioDTO(Comentario c) {
        ComentarioDTO dto = new ComentarioDTO();
        dto.setUsuarioId(c.getUsuarioId());
        dto.setTexto(c.getTexto());
        return dto;
    }

    // Convertir Valoracion -> ValoracionDTO
    private ValoracionDTO toValoracionDTO(Valoracion v) {
        ValoracionDTO dto = new ValoracionDTO();
        dto.setUsuarioId(v.getUsuarioId());
        dto.setPuntuacion(v.getPuntuacion());
        return dto;
    }

    // Actualizar una película existente
    public PeliculaDTO update(String id, PeliculaCreateDTO dto) {

        return peliculaRepository.findById(id)
                .map(p -> {
                    p.setTitulo(dto.getTitulo());
                    p.setGenero(dto.getGenero());

                    return peliculaRepository.save(p);
                })
                .map(this::toDTO)
                .orElse(null);
    }

    // Borrar una película
    public void delete(String id) {
        peliculaRepository.deleteById(id);
    }

    public PeliculaDTO addComentario(String peliculaId, ComentarioDTO dto) {

        Pelicula p = peliculaRepository.findById(peliculaId).orElse(null);

        if (p == null) return null;

        Comentario c = new Comentario();
        c.setUsuarioId(dto.getUsuarioId());
        c.setTexto(dto.getTexto());

        p.getComentarios().add(c);

        return toDTO(peliculaRepository.save(p));
    }

    // Añadir valoración a una película
    public PeliculaDTO addValoracion(String peliculaId, ValoracionDTO dto) {

        Pelicula p = peliculaRepository.findById(peliculaId).orElse(null);

        if (p == null) return null;

        Valoracion v = new Valoracion();
        v.setUsuarioId(dto.getUsuarioId());
        v.setPuntuacion(dto.getPuntuacion());

        p.getValoraciones().add(v);

        return toDTO(peliculaRepository.save(p));
    }

    // Obtener la media de valoraciones de una película
    public double getMediaValoraciones(String peliculaId) {

        Pelicula p = peliculaRepository.findById(peliculaId).orElse(null);

        if (p == null || p.getValoraciones() == null || p.getValoraciones().isEmpty()) {
            return 0;
        }

        return p.getValoraciones()
                .stream()
                .mapToInt(Valoracion::getPuntuacion)
                .average()
                .orElse(0);
    }
}