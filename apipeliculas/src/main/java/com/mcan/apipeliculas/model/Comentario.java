package com.mcan.apipeliculas.model;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Comentario {

    private String usuarioId;
    private String texto;
}