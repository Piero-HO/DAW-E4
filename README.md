# 🎫 Help Desk - Arquitectura de Microservicios

Sistema de **Mesa de Ayuda (Help Desk)** construido con una arquitectura de microservicios usando Spring Boot y Spring Cloud. El proyecto implementa configuración centralizada, descubrimiento de servicios, enrutamiento mediante API Gateway, comunicación entre servicios y tolerancia a fallos.

> Evaluación 04 — Desarrollo de Aplicaciones Web (DAW) — Tecsup

---

## 📋 Tabla de contenidos

- [Arquitectura](#-arquitectura)
- [Tecnologías](#-tecnologías)
- [Servicios y puertos](#-servicios-y-puertos)
- [Requisitos previos](#-requisitos-previos)
- [Cómo ejecutar](#-cómo-ejecutar)
- [Endpoints principales](#-endpoints-principales)
- [Características implementadas](#-características-implementadas)
- [Estructura del proyecto](#-estructura-del-proyecto)

---

## 🏗 Arquitectura

El sistema sigue una arquitectura de microservicios donde cada servicio de negocio es independiente y cuenta con su propia base de datos (patrón *Database per Service*).

```
                          ┌─────────────────┐
                          │   API Gateway   │  :8080
                          │  (punto único)  │
                          └────────┬────────┘
                                   │
                 ┌─────────────────┼─────────────────┐
                 │                 │                 │
         ┌───────▼──────┐  ┌───────▼──────┐  ┌───────▼────────┐
         │ ms-usuarios  │  │  ms-tickets  │  │ ms-asignaciones│
         │    :8081     │  │    :8082     │  │     :8083      │
         └───────┬──────┘  └───────┬──────┘  └───────┬────────┘
                 │                 │                 │
         ┌───────▼──────┐  ┌───────▼──────┐  ┌───────▼────────┐
         │db_usuarios   │  │ db_tickets   │  │db_asignaciones │
         │  MySQL :3307 │  │ MySQL :3308  │  │  MySQL :3309   │
         └──────────────┘  └──────────────┘  └────────────────┘

         ┌──────────────┐         ┌──────────────┐
         │ Config Server│  :8888  │ Eureka Server│  :8761
         │ (config      │         │ (descubri-   │
         │  centralizada)│        │  miento)     │
         └──────────────┘         └──────────────┘
```

**Flujo de comunicación:**
1. Todos los servicios obtienen su configuración del **Config Server** al arrancar.
2. Cada servicio se registra en el **Eureka Server** (descubrimiento).
3. El **API Gateway** enruta las peticiones externas al microservicio correspondiente usando balanceo de carga (`lb://`).
4. **ms-asignaciones** se comunica con **ms-usuarios** vía **OpenFeign** para validar agentes, protegido con **Circuit Breaker**.

---

## 🛠 Tecnologías

| Categoría | Tecnología |
|-----------|-----------|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.4.5 |
| Cloud | Spring Cloud 2024.0.1 |
| Config | Spring Cloud Config |
| Descubrimiento | Netflix Eureka |
| Gateway | Spring Cloud Gateway |
| Comunicación | OpenFeign |
| Tolerancia a fallos | Resilience4j (Circuit Breaker + Retry) |
| Persistencia | Spring Data JPA + Hibernate |
| Base de datos | MySQL 8.0 |
| Observabilidad | Spring Boot Actuator |
| Contenedores | Docker + Docker Compose |
| Build | Maven |

---

## 🔌 Servicios y puertos

| Servicio | Puerto | Descripción |
|----------|--------|-------------|
| config-server | 8888 | Configuración centralizada de todos los servicios |
| eureka-server | 8761 | Registro y descubrimiento de servicios |
| api-gateway | 8080 | Puerta de entrada única y enrutamiento |
| ms-usuarios | 8081 | Gestión de usuarios (CRUD, roles) |
| ms-tickets | 8082 | Gestión de tickets de soporte |
| ms-asignaciones | 8083 | Asignación de agentes a tickets |
| mysql-usuarios | 3307 | Base de datos de usuarios |
| mysql-tickets | 3308 | Base de datos de tickets |
| mysql-asignaciones | 3309 | Base de datos de asignaciones |

---

## ✅ Requisitos previos

- **Docker Desktop** (con Docker Compose)
- **Java 17** y **Maven** (solo si se ejecuta localmente sin Docker)

---

## 🚀 Cómo ejecutar

### Opción A: Con Docker Compose (recomendada)

Levanta todo el sistema (9 contenedores) con un solo comando:

```bash
docker compose up --build
```

Verificar el estado de los contenedores:

```bash
docker compose ps
```

Detener todo:

```bash
docker compose down
```

### Opción B: Ejecución local (IntelliJ)

Para desarrollo, cada servicio puede correrse individualmente. **Orden de arranque obligatorio:**

1. `config-server`
2. `eureka-server`
3. `ms-usuarios`, `ms-tickets`, `ms-asignaciones` (en cualquier orden)
4. `api-gateway`

> En local se usa el perfil por defecto (localhost). En Docker se activa automáticamente el perfil `docker`.

---

## 📡 Endpoints principales

Todas las peticiones pasan por el **API Gateway** (`http://localhost:8080`).

### Usuarios

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/usuarios` | Listar todos |
| GET | `/api/usuarios/{id}` | Buscar por ID |
| POST | `/api/usuarios` | Crear usuario |
| PUT | `/api/usuarios/{id}` | Actualizar |
| DELETE | `/api/usuarios/{id}` | Eliminar |

**Ejemplo de body (POST):**
```json
{
    "nombre": "Harold Salvador",
    "email": "harold@helpdesk.com",
    "password": "1234",
    "rol": "AGENTE"
}
```

### Tickets

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/tickets` | Listar todos |
| GET | `/api/tickets/{id}` | Buscar por ID |
| POST | `/api/tickets` | Crear ticket |
| PUT | `/api/tickets/{id}` | Actualizar |
| DELETE | `/api/tickets/{id}` | Eliminar |

**Ejemplo de body (POST):**
```json
{
    "titulo": "No puedo iniciar sesion",
    "descripcion": "El sistema rechaza mi contraseña correcta",
    "estado": "ABIERTO",
    "idUsuarioCreador": 1
}
```

### Asignaciones

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/asignaciones` | Listar todas |
| GET | `/api/asignaciones/{id}` | Buscar por ID |
| GET | `/api/asignaciones/{id}/detalle-agente` | Datos del agente (vía Feign) |
| POST | `/api/asignaciones` | Crear asignación (valida agente) |
| PUT | `/api/asignaciones/{id}` | Actualizar |
| DELETE | `/api/asignaciones/{id}` | Eliminar |

**Ejemplo de body (POST):**
```json
{
    "idTicket": 1,
    "idAgente": 1,
    "estado": "PENDIENTE"
}
```

### Monitoreo (Actuator)

```
http://localhost:8081/actuator/health          # salud de ms-usuarios
http://localhost:8083/actuator/circuitbreakers # estado del circuit breaker
```

---

## 🎯 Características implementadas

- ✅ **Configuración centralizada** con Spring Cloud Config (perfiles `default` y `docker`)
- ✅ **Descubrimiento de servicios** con Netflix Eureka
- ✅ **API Gateway** con enrutamiento y balanceo de carga
- ✅ **CRUD completo** en los tres microservicios de negocio
- ✅ **Base de datos independiente** por microservicio
- ✅ **Comunicación entre microservicios** con OpenFeign (ms-asignaciones → ms-usuarios)
- ✅ **Tolerancia a fallos** con Resilience4j (Circuit Breaker + Retry + Fallback)
- ✅ **Observabilidad** con Spring Boot Actuator
- ✅ **Contenerización completa** con Docker y Docker Compose
- ✅ **Mensajes personalizados** externalizados en la configuración

### Demostración de resiliencia

Si `ms-usuarios` se detiene, `ms-asignaciones` sigue funcionando: el Circuit Breaker activa un *fallback* que permite crear la asignación marcando el agente como "NO VERIFICADO", en lugar de fallar toda la operación.

---

## 📁 Estructura del proyecto

```
DAW-E4/
├── config-server/          # Configuración centralizada
│   └── src/main/resources/configurations/   # configs de cada servicio
├── eureka-server/          # Servidor de descubrimiento
├── api-gateway/            # Puerta de entrada
├── ms-usuarios/            # Microservicio de usuarios
├── ms-tickets/             # Microservicio de tickets
├── ms-asignaciones/        # Microservicio de asignaciones
├── scripts-sql/            # Scripts SQL de las bases de datos
├── docker-compose.yml      # Orquestación de todos los servicios
└── README.md
```

---

## 👤 Autor

**Harold** — Desarrollo de Aplicaciones Web (DAW), Tecsup
GitHub: [@Piero-HO](https://github.com/Piero-HO)
Repositorio: [DAW-E4](https://github.com/Piero-HO/DAW-E4)
