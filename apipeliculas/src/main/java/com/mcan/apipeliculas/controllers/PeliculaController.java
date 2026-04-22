package com.mcan.apipeliculas.controllers;

import com.mcan.apipeliculas.dto.ComentarioDTO;
import com.mcan.apipeliculas.dto.PeliculaCreateDTO;
import com.mcan.apipeliculas.dto.PeliculaDTO;
import com.mcan.apipeliculas.dto.ValoracionDTO;
import com.mcan.apipeliculas.services.PeliculaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    // Listar todas las películas
    @GetMapping
    public List<PeliculaDTO> getAll() {
        return peliculaService.getAll();
    }

    // Obtener una película por ID
    @GetMapping("/{id}")
    public PeliculaDTO getById(@PathVariable String id) {
        return peliculaService.getById(id);
    }

    // Crear una nueva película
    @PostMapping
    public PeliculaDTO create(@RequestBody PeliculaCreateDTO dto) {
        return peliculaService.create(dto);
    }

    // Actualizar una película existente
    @PutMapping("/{id}")
    public PeliculaDTO update(@PathVariable String id,
                              @RequestBody PeliculaCreateDTO dto) {
        return peliculaService.update(id, dto);
    }

    // Borrar una película
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        peliculaService.delete(id);
    }

    // Añadir comentario a una película
    @PostMapping("/{id}/comentarios")
    public PeliculaDTO addComentario(@PathVariable String id,
                                     @RequestBody ComentarioDTO dto) {
        return peliculaService.addComentario(id, dto);
    }

    // Añadir valoración a una película
    @PostMapping("/{id}/valoraciones")
    public PeliculaDTO addValoracion(@PathVariable String id,
                                     @RequestBody ValoracionDTO dto) {
        return peliculaService.addValoracion(id, dto);
    }

    // Obtener la media de valoraciones de una película
    @GetMapping("/{id}/media")
    public double getMedia(@PathVariable String id) {
        return peliculaService.getMediaValoraciones(id);
    }

}