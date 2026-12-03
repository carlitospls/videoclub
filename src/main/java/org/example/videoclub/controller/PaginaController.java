package org.example.videoclub.controller;

import jakarta.servlet.http.HttpSession;
import org.example.videoclub.model.Pelicula;
import org.example.videoclub.service.PeliculaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class PaginaController {

    int visitasGlobales = 0;

    private final PeliculaService peliculaService;

    public PaginaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
        System.out.println("Crando constructor de PaginaController. Recibimos PeliculaService");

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

        List<Pelicula> peliculas = peliculaService.listar();          // (D)

        model.addAttribute("peliculas", peliculas);
        model.addAttribute("totalPeliculas", peliculas.size());            // (E)
        model.addAttribute("visitasGlobales", visitasGlobales);
        model.addAttribute("visitasIndividuales", visitasIndividuales);
        return "listaPeliculas";
    }


    @GetMapping("/peliculas/nueva")
    public String formularioPelicula(){
        return "formularioPelicula";
    }

    @PostMapping("/peliculas/nueva")
    public String formularioPeliculaPost(){
        return "redirect:/peliculasRuta";
    }


}
