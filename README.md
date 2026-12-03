# Librería PUCE

Java 21, Spring Boot, Thymeleaf y PostgreSQL.

Crear la base `libreria2` en PostgreSQL si no existe y verificar usuario y contraseña en `src/main/resources/application.properties`. Hibernate crea la tabla automáticamente. Si ya existe una tabla de una versión anterior con columnas diferentes, usar una base nueva o migrar los datos previamente.

Windows: ` .\mvnw.cmd spring-boot:run `

Abrir http://localhost:8080. Pruebas: ` .\mvnw.cmd test ` (H2 en memoria).

Se conserva el diseño y las rutas del repositorio original. Se corrigieron referencias de paquetes, servicios duplicados y repositorio anidado. Las pruebas se adaptaron a los campos title y numero_paginas. No se modifican los datos de PostgreSQL directamente.
