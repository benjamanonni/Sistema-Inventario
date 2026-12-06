# Inventory Management System | Angular & Spring Boot

> **English overview:** A full-stack learning project for product inventory management, combining an Angular frontend with a Spring Boot REST backend and MySQL persistence. It explores CRUD operations, layered architecture and client-server communication through JSON.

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

El flujo documentado separa la interfaz, la comunicación HTTP, la lógica de aplicación y el acceso a datos.

```mermaid
flowchart LR
    A["Angular component"] --> B["ProductoService / HttpClient"]
    B -->|"HTTP / JSON"| C["Spring Boot controller"]
    C --> D["Service"]
    D --> E["Repository / JPA"]
    E --> F[("MySQL")]
```

## Alcance y reproducibilidad

El diagrama representa la arquitectura descrita por el proyecto. La estructura exacta del código, los contratos de la API, las versiones de dependencias y las instrucciones de arranque requieren validación adicional.

Para una ejecución local se necesitará configurar el backend y una base MySQL de prueba, instalar las dependencias del frontend y comprobar la URL de la API. No utilizar credenciales ni datos de producción.

## Próximas mejoras

- Documentar requisitos y pasos de instalación reproducibles desde un clon limpio.
- Describir los endpoints con ejemplos de solicitudes y respuestas verificados.
- Incorporar pruebas de servicio y de integración para las operaciones CRUD.
- Verificar validaciones, gestión de errores, configuración y seguridad antes de un despliegue público.

## Estado

Proyecto de aprendizaje. La documentación existente describe las funcionalidades; esta revisión no confirma todavía su ejecución ni la cobertura de pruebas.
