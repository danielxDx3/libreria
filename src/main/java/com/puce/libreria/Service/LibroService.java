package com.puce.libreria.Service;

import com.puce.libreria.Entity.Libro;
import com.puce.libreria.Repositorio.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> leeribros(){
        return libroRepository.findAll();
    }

    public Optional<Libro> buscarLibroById(Long id){
        return libroRepository.findById(id);
    }

    public List<Libro> BuscarLibroTitulo(String inputTitulo){
        if (inputTitulo == null || inputTitulo.isEmpty()){
            return libroRepository.findAll();
        }else {
            return libroRepository.findByTitleContainingIgnoreCase(inputTitulo);
        }
    }

    public Libro guardarlibro(Libro libro){
        libroRepository.save(libro);
        return libro;
    }

    public Libro actualizarLibro(Long id, Libro libro){
        Libro libroExistente = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));

        libroExistente.setTitle(libro.getTitle());
        libroExistente.setEditorial(libro.getEditorial());
        libroExistente.setGenero(libro.getGenero());
        libroExistente.setNumero_paginas(libro.getNumero_paginas());
        libroExistente.setAutor(libro.getAutor());
        libroExistente.setIsbn(libro.getIsbn());
        libroExistente.setAnioPublicacion(libro.getAnioPublicacion());

        return libroRepository.save(libroExistente);
    }

    public boolean existeOtroLibroConTitulo(String titulo, long id) {
        return titulo != null && libroRepository.existsByTitleIgnoreCaseAndIdNot(titulo, id);
    }

    public void eliminarLibro(Long id){
        Libro libroEliminar = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));

        libroRepository.delete(libroEliminar);
    }
}

