package com.michaeldaniel.crud_practice_01.repository;

import com.michaeldaniel.crud_practice_01.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepository extends JpaRepository <Pelicula,Long> {

}
