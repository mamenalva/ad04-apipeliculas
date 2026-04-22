package com.mcan.apipeliculas.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "peliculas")
public class Pelicula {

    @Id
    private String id;
    private String titulo;
    private String genero;

    //LISTA DE COMENTARIOS ANIDADOS
    private List<Comentario> comentarios;

    //LISTA DE VALORACIONES ANIDADAS
    private List<Valoracion> valoraciones;

    //REFERENCIA AL USUARIO QUE CREO LA PELICULA
//    @DBRef
//    private String creadoPor;
}