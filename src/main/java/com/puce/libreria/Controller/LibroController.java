package com.puce.libreria.Controller;

import com.puce.libreria.Entity.Libro;
import com.puce.libreria.Service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public String mostrarLibros(
            @RequestParam(name = "inputLibro", required = false, defaultValue = "") String inputLibro,
            Model model) {
        List<Libro> libros = libroService.BuscarLibroTitulo(inputLibro);
        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);
        return "pages/libroLista";
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new Libro());
        return "pages/libroform";
    }

    @PostMapping("/registrarLibro")
    public String guardarLibro(@Valid @ModelAttribute("libro") Libro libro,
                               BindingResult resultado) {
        // Valida también en el servidor: no se puede saltar la validación HTML.
        if (!resultado.hasFieldErrors("title")
                && libroService.existeOtroLibroConTitulo(libro.getTitle(), libro.getId())) {
            resultado.rejectValue("title", "titulo.duplicado", "Ya existe un libro con ese título");
        }

        if (resultado.hasErrors()) {
            // Conserva los valores ingresados y presenta los errores bajo cada campo.
            return "pages/libroform";
        }

        libroService.guardarlibro(libro);
        return "redirect:/libros";
    }

    @GetMapping("/actualizarLibro/{id}")
    public String actualizarLibro(@PathVariable long id, Model model) {
        Libro libro = libroService.buscarLibroById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no existe"));
        model.addAttribute("libro", libro);
        return "pages/libroform";
    }

    @GetMapping("/eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }
}
