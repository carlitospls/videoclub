package org.example.videoclub.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import

@Controller
public class PaginaController {
    int visitasGlobales = 0;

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
    public String listaPeliculas(Model model, HttpSession session){

        Integer visitasIndividuales = (Integer) session.getAttribute("visitasIndividuales");


        if (visitasIndividuales == null){
            visitasIndividuales = 0;
        }

        visitasIndividuales += 1;

        visitasGlobales += 1;


        model.addAttribute("peliculas", listDePeliculas);
        model.addAttribute("visitasGlobales", visitasGlobales);
        model.addAttribute("visitasIndividuales", visitasIndividuales);
        model.addAttribute("totalPeliculas",  listDePeliculas.size());
        session.setAttribute("visitasIndividuales", visitasIndividuales);
        return "listaPeliculas";
    }


}
