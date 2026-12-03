package com.puce.libreria;

import com.puce.libreria.Entity.Libro;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class EntityValidationTests {

    @Autowired
    private Validator validator;

    private Libro libroValido() {
        return new Libro(0L, "El Principito", "Salamandra", "Fantasía", 96,
                         "Antoine de Saint-Exupéry", "9788498387081", 1943);
    }

    @Test
    void aceptaLibroConDatosCorrectos() {
        assertTrue(validator.validate(libroValido()).isEmpty());
    }

    @Test
    void rechazaIsbnIncorrecto() {
        Libro libro = libroValido();
        libro.setIsbn("ABC-123");
        assertFalse(validator.validateProperty(libro, "isbn").isEmpty());
    }

    @Test
    void rechazaAutorConNumeros() {
        Libro libro = libroValido();
        libro.setAutor("Autor123");
        assertFalse(validator.validateProperty(libro, "autor").isEmpty());
    }

    @Test
    void rechazaNumeroPaginasFueraDeRango() {
        Libro libro = libroValido();
        libro.setNumero_paginas(0);
        assertFalse(validator.validateProperty(libro, "numero_paginas").isEmpty());
    }

    @Test
    void rechazaAnioInvalido() {
        Libro libro = libroValido();
        libro.setAnioPublicacion(1499);
        assertFalse(validator.validateProperty(libro, "anioPublicacion").isEmpty());
    }
}
