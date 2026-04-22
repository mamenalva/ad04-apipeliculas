package com.mcan.apipeliculas.controllers;

import com.mcan.apipeliculas.dto.ComentarioDTO;
import com.mcan.apipeliculas.dto.PeliculaCreateDTO;
import com.mcan.apipeliculas.dto.PeliculaDTO;
import com.mcan.apipeliculas.dto.ValoracionDTO;
import com.mcan.apipeliculas.model.Pelicula;
import com.mcan.apipeliculas.services.PeliculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    // 🔹 LISTAR
    @GetMapping
    public List<PeliculaDTO> getAll() {
        return peliculaService.getAll();
    }

    // 🔹 OBTENER POR ID
    @GetMapping("/{id}")
    public PeliculaDTO getById(@PathVariable String id) {
        return peliculaService.getById(id);
    }

    // 🔹 CREAR
    @PostMapping
    public PeliculaDTO create(@RequestBody PeliculaCreateDTO dto) {
        return peliculaService.create(dto);
    }

    // 🔹 ACTUALIZAR
    @PutMapping("/{id}")
    public PeliculaDTO update(@PathVariable String id,
                              @RequestBody PeliculaCreateDTO dto) {
        return peliculaService.update(id, dto);
    }

    // 🔹 BORRAR
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        peliculaService.delete(id);
    }

    //Añadir comentario a una película
    @PostMapping("/{id}/comentarios")
    public PeliculaDTO addComentario(@PathVariable String id,
                                     @RequestBody ComentarioDTO dto) {
        return peliculaService.addComentario(id, dto);
    }


    @PostMapping("/{id}/valoraciones")
    public PeliculaDTO addValoracion(@PathVariable String id,
                                     @RequestBody ValoracionDTO dto) {
        return peliculaService.addValoracion(id, dto);
    }

    @GetMapping("/{id}/media")
    public double getMedia(@PathVariable String id) {
        return peliculaService.getMediaValoraciones(id);
    }

}