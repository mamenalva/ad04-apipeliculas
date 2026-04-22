package com.mcan.apipeliculas.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ComentarioDTO {

    private String usuarioId;
    private String texto;
}