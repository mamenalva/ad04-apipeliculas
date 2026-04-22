package com.mcan.apipeliculas.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Valoracion {

    private String usuarioId;
    private int puntuacion;
}