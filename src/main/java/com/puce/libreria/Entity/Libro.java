package com.puce.libreria.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "libros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 160, message = "El título no debe superar 160 caracteres")
    @Pattern(regexp = "^[\\p{L}\\p{N}][\\p{L}\\p{N}\\p{M}\\s.,:;¡!¿?()'\"/&+_\\-–—#ºª]*$",
             message = "El título contiene caracteres no permitidos")
    @Column(unique = true, length = 160)
    private String title;

    @NotBlank(message = "La editorial es obligatoria")
    @Size(max = 120, message = "La editorial no debe superar 120 caracteres")
    @Pattern(regexp = "^[\\p{L}\\p{N}][\\p{L}\\p{N}\\p{M}\\s.,&'()\\-]*$",
             message = "La editorial solo admite letras, números y puntuación básica")
    private String editorial;

    @NotBlank(message = "El género es obligatorio")
    @Size(max = 80, message = "El género no debe superar 80 caracteres")
    @Pattern(regexp = "^[\\p{L}][\\p{L}\\p{M}\\s\\-]*$",
             message = "El género solo puede contener letras, espacios y guiones")
    private String genero;

    @NotNull(message = "El número de páginas es obligatorio")
    @Min(value = 1, message = "El libro debe tener al menos una página")
    @Max(value = 20000, message = "El número de páginas no puede superar 20000")
    private Integer numero_paginas;

    // Tres atributos nuevos.
    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 120, message = "El autor no debe superar 120 caracteres")
    @Pattern(regexp = "^[\\p{L}][\\p{L}\\p{M}\\s.'\\-]*$",
             message = "El autor solo puede contener letras, espacios, puntos, apóstrofes y guiones")
    private String autor;

    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "^(?:[0-9]{13}|[0-9]{9}[0-9Xx])$",
             message = "El ISBN debe tener 13 dígitos o 10 caracteres (el último puede ser X)")
    @Column(length = 13)
    private String isbn;

    @NotNull(message = "El año de publicación es obligatorio")
    @Min(value = 1500, message = "El año debe ser 1500 o posterior")
    @Max(value = 2100, message = "El año debe ser 2100 o anterior")
    private Integer anioPublicacion;
}
