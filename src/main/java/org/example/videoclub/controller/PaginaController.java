package org.example.videoclub.controller;

import jakarta.servlet.http.HttpSession;
import org.example.videoclub.model.Pelicula;
import org.example.videoclub.repository.PeliculaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PaginaController {
    int visitasGlobales = 0;

    PeliculaRepository peliculaRepository;

    public PaginaController(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @GetMapping("/acercaDe")
    public String acercaDe(){
        return "acercaDeVista";
    }

    @GetMapping("/videoclub")
    public String inicio(){
        return "videoclub";
    }

    @GetMapping("/")
    public String portada(){
        return "portada";
    }

    @GetMapping("/peliculasRuta")
    public String listaPeliculas(Model model,HttpSession session){

        Integer visitasIndividuales = (Integer) session.getAttribute("visitasIndividuales");
        if (visitasIndividuales == null){
            visitasIndividuales = 0;
        }
        visitasIndividuales += 1;
        visitasGlobales += 1;
        session.setAttribute("visitasIndividuales", visitasIndividuales);

        List<Pelicula> peliculas = peliculaRepository.findAll();          // (D)

        model.addAttribute("peliculas", peliculas);
        model.addAttribute("totalPeliculas", peliculas.size());            // (E)
        model.addAttribute("visitasGlobales", visitasGlobales);
        model.addAttribute("visitasIndividuales", visitasIndividuales);
        session.setAttribute("visitasIndividuales", visitasIndividuales);
        return "listaPeliculas";
    }


}
