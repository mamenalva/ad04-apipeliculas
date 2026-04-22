package com.mcan.apipeliculas.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ValoracionDTO {

    private String usuarioId;
    private int puntuacion;
}