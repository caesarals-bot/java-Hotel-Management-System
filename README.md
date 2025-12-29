# 🏨 Hotel Management System (Dockerized)

> **Versión:** 1.0.0 (Release Semana 7)  
> **Estado:** 🟢 Estable / 🟡 Preparando Semana 8  
> **Infraestructura:** Java Swing (Host) + MySQL 8.0 (Docker Container)

## 📖 Descripción del Proyecto

Aplicación de escritorio desarrollada en Java bajo el patrón **MVC**, diseñada para interactuar con una base de datos **MySQL contenerizada**. El sistema permite la gestión integral (CRUD) de hoteles, demostrando la integración entre una aplicación cliente (Java) y un servicio de datos aislado (Docker).

---

## 🐳 Infraestructura Docker

Este proyecto no requiere una instalación local de MySQL Server. La base de datos se ejecuta dentro de un contenedor Docker, garantizando un entorno limpio y reproducible.

### Configuración del Contenedor (`docker-compose.yml`)
*   **Servicio:** `db` (Imagen: `mysql:8.0`)
*   **Nombre del Contenedor:** `mysql_hr_system`
*   **Puerto Expuesto:** `3306` (Mapeado al `3306` de tu localhost)
*   **Persistencia:** Volumen `db_data` (Los datos sobreviven si apagas el contenedor).

### Credenciales de Acceso
Estas credenciales están definidas en las variables de entorno del `docker-compose.yml` y deben coincidir con la clase `DBConnector.java`:

| Variable | Valor | Descripción |
| :--- | :--- | :--- |
| **Host** | `localhost` | Conexión vía JDBC |
| **Port** | `3306` | Puerto estándar MySQL |
| **Database** | `semana7` | Base de datos principal |
| **User** | `root` | Usuario administrador |
| **Password** | `root_password` | Contraseña definida en el compose |

---

## 🚀 Guía de Despliegue

### Prerrequisitos
1.  **Docker Desktop** (Debe estar corriendo).
2.  **Java JDK 8+**.
3.  **MySQL Connector/J** (Driver JDBC).

### Paso 1: Desplegar Infraestructura
En la raíz del proyecto (donde está el `docker-compose.yml`), ejecuta:

```bash
docker-compose up -d
```
*Esto descargará la imagen de MySQL 8.0 e iniciará el servicio en segundo plano.*

### Paso 2: Inicialización de Esquema (Manual)
Aunque el contenedor está corriendo, la tabla debe crearse manualmente la primera vez (simulación de entorno educativo).

1.  Conéctate a la BD usando tu cliente favorito (Workbench/DBeaver) con las credenciales de arriba.
2.  Ejecuta el script de inicialización:

```sql
-- Aseguramos usar la base de datos definida en el entorno Docker
USE semana7;

-- Tabla con ID Auto-Incremental (Mejora Semana 7)
CREATE TABLE IF NOT EXISTS Hoteles (
    hotel_id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    ubicacion VARCHAR(100),
    numero_de_habitaciones INT,
    tarifa DECIMAL(18,2),    -- Sprint 5: BigDecimal
    observacion VARCHAR(100) -- Sprint 6: Preparado para futura implementación
);
```

### Paso 3: Ejecutar Cliente Java
1.  Abre el proyecto en IntelliJ IDEA.
2.  Verifica que `src/POO2MLGSemana8/service/DBConnector.java` apunte a `jdbc:mysql://localhost:3306/semana7`.
3.  Ejecuta `Main.java`.

---

## 🏗️ Arquitectura del Software

El proyecto desacopla la lógica de negocio de la interfaz y los datos:

*   **Backend (Docker):** MySQL 8.0 gestionando la persistencia y concurrencia.
*   **Frontend (Java Swing):** Interfaz de usuario para captura de datos.
*   **Middleware (JDBC):** `DBConnector` actúa como puente, gestionando la comunicación TCP/IP con el contenedor.

### Estructura de Archivos
```bash
HotelAppGUIUpdate/
├── docker-compose.yml        # Orquestación del contenedor de BD
├── README.md                 # Documentación técnica
└── src/POO2MLGSemana8/
    ├── controller/           # Lógica: HotelController
    ├── model/                # Datos: Hotel (POJO)
    ├── service/              # Infra: DBConnector (JDBC)
    └── view/                 # UI: HotelForm (Swing)
```

---

## 📅 Roadmap (Sprints)

### ✅ Semana 7: Consolidación (Completado)
- [x] **Infraestructura:** Migración a Docker Compose.
- [x] **Sprint 5:** Manejo de datos financieros (`BigDecimal`) para Tarifas.
- [x] **UX:** Selección de registros desde la lista visual.

### 🚧 Semana 8: Evolución (Próximamente)
- [ ] **Sprint 6:** Implementación funcional del campo `observacion`.
    - *Nota:* La columna ya existe en la BD Dockerizada, pendiente integración en la UI.

---

**Nota para el Evaluador:** Asegúrese de que el puerto 3306 no esté ocupado por otro servicio de MySQL local antes de levantar el contenedor.
