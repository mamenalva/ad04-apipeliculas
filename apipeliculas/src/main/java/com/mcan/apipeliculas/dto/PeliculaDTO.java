package com.mcan.apipeliculas.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PeliculaDTO {

    private String id;
    private String titulo;
    private String genero;

    private String creadoPorNombre;

    private List<ComentarioDTO> comentarios;
    private List<ValoracionDTO> valoraciones;
}