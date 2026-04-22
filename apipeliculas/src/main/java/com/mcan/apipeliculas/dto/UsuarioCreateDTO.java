package com.mcan.apipeliculas.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioCreateDTO {
    private String nombre;
    private String email;
    private String contraseña;
}
