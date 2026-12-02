package org.example.videoclub.service;

import org.example.videoclub.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

@Service
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }


}
