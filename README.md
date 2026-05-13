# Sistema de Gestión de Alquiler de Vehículos

Proyecto académico desarrollado en Java con Spring Boot bajo arquitectura de microservicios.

## Componentes

- eureka-server: servidor de descubrimiento de servicios.
- gateway-server: punto único de entrada al backend.
- vehiculos-service: microservicio encargado del CRUD de vehículos.
- operaciones-service: microservicio encargado de gestionar solicitudes de alquiler.

## Tecnologías usadas

- Java 17
- Spring Boot
- Spring Cloud Eureka
- Spring Cloud Gateway
- OpenFeign
- PostgreSQL
- Docker Compose
- Maven

## Ejecución local con Maven

Ejecutar primero Eureka:

```bash
cd eureka-server
mvn spring-boot:run
```
Luego ejecutar los demás servicios:
```bash
cd vehiculos-service
mvn spring-boot:run
```
```bash
cd operaciones-service
mvn spring-boot:run
```
```bash
cd gateway-server
mvn spring-boot:run
```

## Ejecución con Docker Compose

Para ejecutar el sistema completo se requiere tener instalado y activo Docker Desktop.

Desde la raíz del proyecto, ejecutar:

```bash
docker compose up --build
```

## Endpoints principales
Vehículos

- GET http://localhost:8080/api/vehiculos
- POST http://localhost:8080/api/vehiculos
- GET http://localhost:8080/api/vehiculos/{id}
- PUT http://localhost:8080/api/vehiculos/{id}
- DELETE http://localhost:8080/api/vehiculos/{id}

Operaciones
- POST http://localhost:8080/api/operaciones/alquileres
- POST http://localhost:8080/api/operaciones/alquileres/{vehiculoId}/cancelar
