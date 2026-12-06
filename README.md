# Inventory Management System | Angular & Spring Boot

> **English overview:** A full-stack learning project for product inventory management, combining an Angular frontend with a Spring Boot REST backend and MySQL persistence. It explores CRUD operations, layered architecture and client-server communication through JSON.

Aplicación full stack para la gestión de productos, desarrollada con Angular en el frontend y Spring Boot en el backend.

El proyecto permite realizar operaciones CRUD sobre productos y comunicar ambas aplicaciones mediante una API REST. El código actual implementa listado, búsqueda, alta y eliminación; la edición explícita está pendiente.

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

## API y ejecución local

| Method | Endpoint | Purpose |
| --- | --- | --- |
| GET | `/inventario/productos` | List products |
| GET | `/inventario/productos/{id}` | Find by ID |
| POST | `/inventario/productos` | Save a product |
| DELETE | `/inventario/productos/{id}` | Delete a product |

Backend: Java 17 y Spring Boot 4.1.0 (versiones declaradas en `inventarios/pom.xml`). Frontend: Angular 21.2 y TypeScript 5.9 (versiones declaradas en `inventarioAngular/package.json`).

Configurar en el entorno del proceso `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` con una base MySQL de prueba y un esquema compatible. No guardar credenciales en Git. La aplicación utiliza `ddl-auto=none`.

Desde `inventarios/`, ejecutar `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). Desde `inventarioAngular/`, ejecutar `npm ci` y `npm start` en otra terminal. La API usa el puerto 8081 y el frontend el 4200. Estos comandos se derivan de los archivos del repositorio; no se ha verificado un arranque limpio.

## Alcance y reproducibilidad

El diagrama representa la arquitectura descrita por el proyecto. Se revisaron los archivos de configuración, controlador, servicio y cliente HTTP. Falta verificar la ejecución y la compatibilidad efectiva de dependencias.

Para una ejecución local se necesitará configurar el backend y una base MySQL de prueba, instalar las dependencias del frontend y comprobar la URL de la API. No utilizar credenciales ni datos de producción.

## Próximas mejoras

- Validar el arranque desde un clon limpio y proporcionar un esquema MySQL reproducible.
- Completar edición explícita, devolver una lista vacía en lugar de null y validar datos de entrada.
- Describir los endpoints con ejemplos de solicitudes y respuestas verificados.
- Incorporar pruebas de servicio y de integración para las operaciones CRUD.
- Verificar validaciones, gestión de errores, configuración y seguridad antes de un despliegue público.

## Estado

Proyecto de aprendizaje. La documentación existente describe las funcionalidades; esta revisión no confirma todavía su ejecución ni la cobertura de pruebas.
