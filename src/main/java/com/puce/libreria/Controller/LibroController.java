package com.puce.libreria.Controller;

import com.puce.libreria.Entity.Libro;
import com.puce.libreria.Service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@Controller
@RequestMapping("/libros")
public class LibroController {

    //Inyeccion de dependencias  ppor campo
    @Autowired
    private LibroService libroService;

    @GetMapping
    public String mostrarLibros(@RequestParam(name = "inputLibro", required = false, defaultValue = "")String inputLibro, Model model){
        List<Libro> libros = libroService.BuscarLibroTitulo(inputLibro);
        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);
        return "pages/libroLista";

    }

    @GetMapping("/formulario")
    public String mostrarformulario(Model model){
        Libro libro = new Libro();
        model.addAttribute("libro", libro);

        return "pages/libroform";
    }
    @PostMapping("/registrarLibro")
    public String guardarLibro(Libro libro){
        libroService.guardarlibro(libro);
        return "redirect:/libros";
    }
    @GetMapping("/actualizarLibro/{id}")
    public String actualizarLibro(@PathVariable long id, Model model){
        Optional<Libro> libro = libroService.buscarLibroById(id);
        model.addAttribute("libro", libro.orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Libro no existe")));
        return "pages/libroform";
    }

    @GetMapping("/eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable Long id){
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }


}
