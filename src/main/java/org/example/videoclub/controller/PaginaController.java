package org.example.videoclub.controller;

import jakarta.servlet.http.HttpSession;
import org.example.videoclub.repository.PeliculaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginaController {
    int visitasGlobales = 0;

    PeliculaRepository peliculaRepository;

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
    public String listaPeliculas(Model model, PeliculaRepository peliculaRepository, HttpSession session){

        Integer visitasIndividuales = (Integer) session.getAttribute("visitasIndividuales");


        if (visitasIndividuales == null){
            visitasIndividuales = 0;
        }

        visitasIndividuales += 1;

        visitasGlobales += 1;


        model.addAttribute("peliculas", peliculaRepository.findAll());
        model.addAttribute("visitasGlobales", visitasGlobales);
        model.addAttribute("visitasIndividuales", visitasIndividuales);
        model.addAttribute("totalPeliculas",  peliculaRepository.size());
        session.setAttribute("visitasIndividuales", visitasIndividuales);
        return "listaPeliculas";
    }


}
