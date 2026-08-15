# Inventario Full Stack

Aplicación full stack para la gestión de productos, desarrollada con Angular en el frontend y Spring Boot en el backend.

El proyecto permite realizar operaciones CRUD sobre productos y comunicar ambas aplicaciones mediante una API REST.

## Tecnologías utilizadas

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven
- MySQL

### Frontend
- Angular
- TypeScript
- HTML
- Bootstrap
- HttpClient
- RxJS

## Funcionalidades

- Listar productos
- Buscar producto por ID
- Agregar productos
- Actualizar productos
- Eliminar productos
- Manejo de respuestas HTTP
- Manejo de errores como `404 Not Found`
- Comunicación entre Angular y Spring Boot mediante JSON

## Arquitectura

El backend está organizado en capas:
Controller
    ↓
Service
    ↓
Repository
    ↓
Base de datos

El fronted esta organizado en capas:
Componente Angular
    ↓
ProductoService
    ↓
HttpClient
    ↓
API REST Spring Boot
