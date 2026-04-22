package com.mcan.apipeliculas.repositories;

import com.mcan.apipeliculas.model.Pelicula;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeliculaRepository extends MongoRepository<Pelicula, String> {

//    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
//    List<Pelicula> findByDirectorIgnoreCase(String director);
//    List<Pelicula> findByGeneroContaining(String genero);
}