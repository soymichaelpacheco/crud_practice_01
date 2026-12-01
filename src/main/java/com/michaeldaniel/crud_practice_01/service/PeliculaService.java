package com.michaeldaniel.crud_practice_01.service;

import com.michaeldaniel.crud_practice_01.model.Pelicula;
import com.michaeldaniel.crud_practice_01.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {
    @Autowired
    private PeliculaRepository peliculaRepository;

    public List<Pelicula>listarTodas(){
        return peliculaRepository.findAll();
    }

    public Pelicula guardar(Pelicula pelicula){
        return peliculaRepository.save(pelicula);
    }

    public Pelicula obtenerPorid(Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        peliculaRepository.deleteById(id);
    }
}
