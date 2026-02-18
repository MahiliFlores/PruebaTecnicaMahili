## Sistema de Gestión Escolar - API REST
Este proyecto es una solución integral para la gestión de alumnos, maestros, cursos y horarios, desarrollada como parte de una evaluación técnica para el rol de Java Developer Junior. La aplicación demuestra el dominio de la arquitectura de microservicios, principios POO, y manejo de bases de datos relacionales.



## Tecnologías Utilizadas

Lenguaje: Java 17
Framework: Spring Boot 
Persistencia: Spring Data JPA / Hibernate
Base de Datos: Oracle Database (Express Edition)
Gestión de Dependencias: Maven
Herramientas: Lombok
Pruebas de API: Postman


## Arquitectura del Proyecto
Se encuentra organizado en las siguientes capas:

Entities: Modelado de datos con JPA (Encapsulamiento y Relaciones).
DTOs (Data Transfer Objects): Desacoplamiento de la base de datos de la capa de presentación.
Mappers: Transformación segura de datos.
Repositories: Interfaz de comunicación con Oracle SQL.
Services: Implementación de la lógica de negocio y validaciones.
Controllers: Exposición de endpoints RESTful con manejo de códigos de estado HTTP adecuados.
Global Exception Handler: Centralización del manejo de errores (400, 404, 409, 500).


## Configuración y Ejecución
Requisitos Previos
JDK 17 instalado.
Instancia de Oracle Database activa.
Maven 3.6+.

## Pasos
Clonar el repositorio:

# Configurar Base de Datos:
Editar el archivo src/main/resources/application.properties con sus credenciales de Oracle

# Ejecutar Scripts:
Los scripts de creación de tablas e inserción de datos iniciales se encuentran en la carpeta /sql.

# Correr la aplicación

# Estructura de Base de Datos
El diseño relacional asegura la integridad mediante el uso de llaves primarias, foráneas y restricciones de unicidad.


## Validaciones de Negocio

Se implementaron reglas para garantizar la calidad de la información:

Validación de Horarios: El sistema impide el traslape de horas para un mismo grupo o aula.

Integridad Referencial: Bloqueo de eliminación de maestros o cursos que tengan grupos activos (Error 409 Conflict).

Unicidad de Inscripción: Un alumno no puede ser inscrito dos veces en el mismo grupo.

Formatos: Validación mediante RegEx para correos electrónicos y números telefónicos.