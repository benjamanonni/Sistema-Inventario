# Inventory Management System | Angular & Spring Boot

> **English overview:** A full-stack learning project for product inventory management, combining an Angular frontend with a Spring Boot REST backend and MySQL persistence. It explores CRUD operations, layered architecture and client-server communication through JSON.

Aplicación full stack para la gestión de productos, desarrollada con Angular en el frontend y Spring Boot en el backend.

El proyecto permite realizar operaciones CRUD sobre productos y comunicar ambas aplicaciones mediante una API REST. El código incluye listado, búsqueda, alta, edición explícita y eliminación; la ejecución integral aún debe verificarse.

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
- Editar productos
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
| POST | `/inventario/productos` | Create a product (201) |
| PUT | `/inventario/productos/{id}` | Update a product |
| DELETE | `/inventario/productos/{id}` | Delete a product |

Backend: Java 17 y Spring Boot 4.1.0 (versiones declaradas en `inventarios/pom.xml`). Frontend: Angular 21.2 y TypeScript 5.9 (versiones declaradas en `inventarioAngular/package.json`).

Configurar en el entorno del proceso `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` con una base MySQL de prueba y un esquema compatible. Se incluye `inventarios/db/schema.sql` como esquema inicial para una base local vacía. No guardar credenciales en Git. La aplicación utiliza `ddl-auto=none`.

Desde `inventarios/`, ejecutar `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). Desde `inventarioAngular/`, ejecutar `npm ci` y `npm start` en otra terminal. La API usa el puerto 8081 y el frontend el 4200. Estos comandos se derivan de los archivos del repositorio; no se ha verificado un arranque limpio.

## Alcance y reproducibilidad

El diagrama representa la arquitectura descrita por el proyecto. Se revisaron los archivos de configuración, controlador, servicio y cliente HTTP. La compilación y las pruebas unitarias iniciales se verificaron en CI; falta verificar la ejecución integrada con MySQL.

Para una ejecución local se necesitará configurar el backend y una base MySQL de prueba, instalar las dependencias del frontend y comprobar la URL de la API. No utilizar credenciales ni datos de producción.

## Próximas mejoras

- Validar el arranque desde un clon limpio y el esquema inicial MySQL.
- Verificar la edición, los estados de carga y las validaciones de extremo a extremo.
- Describir los endpoints con ejemplos de solicitudes y respuestas verificados.
- Ampliar las pruebas unitarias del servicio y añadir pruebas de integración para las operaciones CRUD.
- Verificar validaciones, gestión de errores, configuración y seguridad antes de un despliegue público.

## Estado

Proyecto de aprendizaje. La documentación existente describe las funcionalidades; la compilación y las tres pruebas unitarias iniciales están verificadas, no la ejecución integral ni la cobertura.

## Pruebas iniciales

`ProductoServicioTests` cubre lista vacía, rechazo de precio negativo y edición de un ID inexistente. Ejecutar desde `inventarios/`: `./mvnw -Dtest=ProductoServicioTests test` (Windows: `mvnw.cmd -Dtest=ProductoServicioTests test`). El test de contexto existente requiere configuración MySQL. [GitHub Actions — ejecución exitosa](https://github.com/benjamanonni/Sistema-Inventario/actions/runs/47595339386): 3 pruebas del servicio aprobadas, 0 fallos; instalación y compilación de Angular exitosas. El test de contexto MySQL y las pruebas end-to-end no fueron ejecutados.
