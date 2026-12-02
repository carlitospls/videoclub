package org.example.videoclub.service;

import org.example.videoclub.model.Pelicula;
import org.example.videoclub.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
        System.out.println("Crando constructor de PeliculaService. Recibimos PeliculasRepository");
    }

    public List<Pelicula> listar() {
        return peliculaRepository.findAll();
    }

}
