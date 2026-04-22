package com.mcan.apipeliculas.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

import java.util.ArrayList;


@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;
    private String nombre;
    private String email;
    private String password;
    private String fechaRegistro;

    //LISTA DE PELICULAS FAVORITAS
    private List<String> favoritas;
}