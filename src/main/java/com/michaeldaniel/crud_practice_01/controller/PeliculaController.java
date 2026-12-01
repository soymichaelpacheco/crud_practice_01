package com.michaeldaniel.crud_practice_01.controller;

import com.michaeldaniel.crud_practice_01.model.Pelicula;
import com.michaeldaniel.crud_practice_01.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/peliculas")
public class PeliculaController {
    @Autowired
    private PeliculaService peliculaService;


    @GetMapping
    public String listarPeliculas(Model model){
        model.addAttribute("peliculas", peliculaService.listarTodas());
        return "pelicula-list";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevaPelicula(Model model){
        model.addAttribute("pelicula", new Pelicula());
        return "pelicula-form";
    }

    @PostMapping
    public String guardarPelicula(Pelicula pelicula){
        peliculaService.guardar(pelicula);
        return "redirect:/peliculas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarPelicula(@PathVariable Long id, Model model){
        model.addAttribute("pelicula", peliculaService.obtenerPorid(id));
        return "pelicula-form";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarPelicula(@PathVariable Long id){
        peliculaService.eliminar(id);
        return "redirect:/peliculas";
    }

}
