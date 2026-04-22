package com.mcan.apipeliculas.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PeliculaCreateDTO {

    private String titulo;
    private String genero;

    //private String creadoPorId; // referencia al usuario
}