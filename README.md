# Librería PUCE

Java 21, Spring Boot, Thymeleaf y PostgreSQL.

Crear la base `libreria2` en PostgreSQL si no existe y verificar usuario y contraseña en `src/main/resources/application.properties`. Hibernate crea la tabla automáticamente. Si ya existe una tabla de una versión anterior con columnas diferentes, usar una base nueva o migrar los datos previamente.

Windows: ` .\mvnw.cmd spring-boot:run `

Abrir http://localhost:8080. Pruebas: ` .\mvnw.cmd test ` (H2 en memoria).

Se conserva el diseño y las rutas del repositorio original. Se corrigieron referencias de paquetes, servicios duplicados y repositorio anidado. Las pruebas se adaptaron a los campos title y numero_paginas. No se modifican los datos de PostgreSQL directamente.

## Ampliación del formulario

Se añadieron **autor**, **ISBN** y **año de publicación** a la entidad `Libro`, al formulario de alta/edición y al catálogo. El formulario usa `pattern` (expresiones regulares HTML) y el controlador comprueba de nuevo los datos con Bean Validation (`@Valid`, `@Pattern`, `@NotBlank`, `@Min`, `@Max`). Los errores aparecen bajo el campo correspondiente y los valores se conservan al enviar un formulario no válido.

- **Título:** comienza con letra o número, máximo 160 caracteres.
- **Autor:** letras (con tildes), espacios, puntos, apóstrofes y guiones, máximo 120 caracteres.
- **Editorial:** comienza con letra o número; el servidor restringe los símbolos permitidos, máximo 120 caracteres.
- **Género:** letras, espacios y guiones, máximo 80 caracteres.
- **Número de páginas:** entero entre 1 y 20000.
- **ISBN:** 13 dígitos o formato ISBN-10 con 9 dígitos seguidos de otro dígito o `X`, sin guiones (valida formato, no dígito de control).
- **Año:** entero entre 1500 y 2100.

La comprobación del título duplicado muestra un error en lugar de intentar insertar un valor repetido. Para ejecutar la aplicación sigue siendo necesario configurar la base de datos definida en `application.properties`; no se incluyó ningún cambio manual ni borrado de los registros existentes.
