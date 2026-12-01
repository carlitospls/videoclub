package org.example.videoclub.repository;

import org.example.videoclub.model.Pelicula;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PeliculaRepository {

    Pelicula pelicula1 = new Pelicula("La vida es bella", 1988, 180,2);
    Pelicula pelicula2 = new Pelicula("Hulk", 2006, 130,4);
    Pelicula pelicula3 = new Pelicula("Hulk 2", 2009, 140,2);
    Pelicula pelicula4 = new Pelicula("Mortadelo y Filemón", 2012, 120,0);
    Pelicula pelicula5 = new Pelicula("Spiderman 3", 2026, 180,150);

    List<Pelicula> listDePeliculas = List.of(pelicula1,pelicula2,pelicula3,pelicula4,pelicula5);
}
