package com.mcan.apipeliculas.dto;

import lombok.*;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioDTO {

    private String id;
    private String nombre;
    private String email;

    private List<String> favoritasIds;
}