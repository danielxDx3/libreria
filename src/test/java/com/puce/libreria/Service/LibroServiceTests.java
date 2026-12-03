package com.puce.libreria.Service;

import com.puce.libreria.Entity.Libro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class LibroServiceTests {
    @Autowired private LibroService servicio;

    @Test
    void operacionesCrud() {
        Libro libro = servicio.guardarlibro(new Libro(0L, "Zelda", "Editorial", "Fantasía", 100, "Autor Ejemplo", "9788498387081", 2000));
        long id = libro.getId();
        assertTrue(id > 0);
        assertTrue(servicio.buscarLibroById(id).isPresent());
        assertEquals(1, servicio.BuscarLibroTitulo("zelda").size());
        servicio.actualizarLibro(id, new Libro(id, "Zelda II", "Editorial", "Fantasía", 120, "Otro Autor", "9788498387082", 2005));
        assertEquals("Zelda II", servicio.buscarLibroById(id).orElseThrow().getTitle());
        assertEquals("Otro Autor", servicio.buscarLibroById(id).orElseThrow().getAutor());
        assertEquals(2005, servicio.buscarLibroById(id).orElseThrow().getAnioPublicacion());
        servicio.eliminarLibro(id);
        assertTrue(servicio.buscarLibroById(id).isEmpty());
    }
}
