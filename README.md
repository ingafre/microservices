
# Sistema de Gestión de Cliente y Cuenta con Microservicios

Este proyecto está compuesto por dos microservicios desarrollados en Spring Boot, que interactúan entre sí usando comunicación asíncrona mediante Kafka. Los servicios permiten la gestión de clientes y sus respectivas cuentas bancarias, así como los movimientos asociados.

## Microservicios

### 1. ms-clientes

Encargado de manejar la información personal de los clientes.

#### Funcionalidades principales:
- CRUD de Cliente
- Publicación de eventos de creación a Kafka (`cliente-topic`)

#### Endpoints:
- `GET /clientes` - Listar clientes
- `GET /clientes/{id}` - Obtener cliente por ID
- `POST /clientes` - Crear cliente
- `PUT /clientes/{id}` - Actualizar cliente
- `DELETE /clientes/{id}` - Eliminar cliente

### 2. ms-cuentas

Administra las cuentas y movimientos asociados a cada cliente.

#### Funcionalidades principales:
- CRUD de Cuentas
- CRUD de Movimientos (solo eliminación, no actualización)
- Escucha de eventos Kafka (`cliente.creado`) para sincronizar datos del cliente

#### Endpoints:
- `GET /cuentas` - Listar cuentas
- `GET /cuentas/{id}` - Obtener cuenta por ID
- `POST /cuentas` - Crear cuenta
- `PUT /cuentas/{id}` - Actualizar cuenta
- `DELETE /cuentas/{id}` - Eliminar cuenta

- `GET /movimientos` - Listar movimientos
- `GET /movimientos/{id}` - Obtener movimiento por ID
- `POST /movimientos` - Crear movimiento
- `DELETE /movimientos/{id}` - Eliminar movimiento

- `GET /reportes?clienteId=2&fechaInicio=YYYY-MM-dd&fechaFin=YYYY-MM-dd` - Reporte de estado de cuenta por fecha

---

## Estructura de Carpetas

```
ms-clientes/
cms-cuentas/
BaseDatos.sql
README.md
docker-compose.yml
```

---

## Configuración de Docker

### docker-compose.yml

Este archivo orquesta los siguientes servicios:
- Kafka + Zookeeper
- PostgreSQL (base de datos compartida)
- cliente-persona-service
- cuenta-movimientos-service

```yaml
version: '3.8'

services:

  postgres:
    image: postgres:15
    container_name: postgres
    environment:
      POSTGRES_USER: sofka_user
      POSTGRES_PASSWORD: sofka_password
      POSTGRES_DB: sofka_db
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data
      - ./initdb/BaseDatos.sql:/docker-entrypoint-initdb.d/BaseDatos.sql

  zookeeper:
    image: confluentinc/cp-zookeeper:7.5.0
    container_name: zookeeper
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
      ZOOKEEPER_TICK_TIME: 2000

  kafka:
    image: confluentinc/cp-kafka:7.5.0
    container_name: kafka
    depends_on:
      - zookeeper
    ports:
      - "9092:9092"
    environment:
      KAFKA_BROKER_ID: 1
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://kafka:9092
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1

  ms-clientes:
    build:
      context: ./ms-clientes
    container_name: ms-clientes
    ports:
      - "8081:8081"
    depends_on:
      - postgres
      - kafka
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/sofka_db
      SPRING_DATASOURCE_USERNAME: sofka_user
      SPRING_DATASOURCE_PASSWORD: sofka_password
      SPRING_KAFKA_BOOTSTRAP_SERVERS: kafka:9092

  ms-cuentas:
    build:
      context: ./ms-cuentas
    container_name: ms-cuentas
    ports:
      - "8082:8082"
    depends_on:
      - postgres
      - kafka
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/sofka_db
      SPRING_DATASOURCE_USERNAME: sofka_user
      SPRING_DATASOURCE_PASSWORD: sofka_password
      SPRING_KAFKA_BOOTSTRAP_SERVERS: kafka:9092

volumes:
  pgdata:

```

## Base de datos

Usa PostgreSQL. Se provee un archivo `BaseDatos.sql` con datos iniciales.

---

## Cómo levantar el proyecto

1. Clonar el repositorio
2. Ejecutar:

```bash
docker-compose up --build
```

3. Verificar los servicios:
- Cliente API: `http://localhost:8081`
- Cuenta API: `http://localhost:8082`

---

## Requisitos

- Docker
- Docker Compose
- Java 21 (para builds locales)
- Maven

---

## Contacto

Este proyecto es parte de una prueba técnica para desarrollador Java Senior.
