package com.puce.libreria.Repositorio;

import com.puce.libreria.Entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTitleContainingIgnoreCase(String titulo);
    boolean existsByTitleIgnoreCaseAndIdNot(String titulo, long id);
}
