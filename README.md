# Sistema de Gestión de Solicitudes de Soporte Técnico

## Descripción

API RESTful desarrollada con Spring Boot que permite a una empresa de servicios tecnológicos registrar, consultar, actualizar y eliminar solicitudes de soporte técnico. Reemplaza el uso de papel o correos desorganizados con un sistema estructurado y de fácil acceso.

---

## Objetivo

Administrar solicitudes de soporte técnico mediante operaciones CRUD completas, aplicando principios de Programación Orientada a Objetos, arquitectura en capas y buenas prácticas de APIs REST.

---

## Tecnologías utilizadas

| Tecnología        | Versión        |
|-------------------|----------------|
| Java JDK          | 21 (Temurin)   |
| Spring Boot       | 3.3.5          |
| Maven             | 3.9.x (wrapper)|
| Validación        | Jakarta Validation (spring-boot-starter-validation) |
| IDE               | IntelliJ IDEA  |
| Pruebas           | Postman        |
| Almacenamiento    | En memoria (List<Solicitud>) |

---

## Requisitos previos

- Java JDK 21 instalado y configurado en `JAVA_HOME`
- IntelliJ IDEA (Community o Ultimate)
- Postman (para pruebas de endpoints)
- Conexión a internet (primera ejecución descarga dependencias Maven)

---

## Estructura de paquetes

```
solicitudes-soporte/
├── pom.xml
├── mvnw.cmd                          ← Maven Wrapper para Windows
├── postman/
│   └── Solicitudes-Soporte-Tecnico.postman_collection.json
├── src/
│   └── main/
│       ├── java/com/empresa/soporte/
│       │   ├── SolicitudesSoporteApplication.java   ← Clase principal
│       │   ├── model/
│       │   │   ├── Cliente.java
│       │   │   ├── Tecnico.java
│       │   │   └── Solicitud.java
│       │   ├── dto/
│       │   │   ├── SolicitudRequest.java
│       │   │   └── SolicitudResponse.java
│       │   ├── service/
│       │   │   ├── SolicitudService.java       ← Interfaz
│       │   │   └── SolicitudServiceImpl.java   ← Implementación
│       │   ├── controller/
│       │   │   └── SolicitudController.java
│       │   └── exception/
│       │       ├── RecursoNoEncontradoException.java
│       │       └── GlobalExceptionHandler.java
│       └── resources/
│           └── application.properties
```

---

## Instrucciones para abrir y ejecutar en IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Ir a **File → Open** y seleccionar la carpeta del proyecto:
   ```
   C:\Users\OSCAR-HD\Desktop\1 ZEGEL - PC\PROYECTOS_DESARROLLADOS\CICLO_4\COMPONENTES_NEGOCIO\solicitudes-soporte
   ```
3. IntelliJ detectará automáticamente el `pom.xml` como proyecto Maven.
4. Esperar a que IntelliJ descargue las dependencias (barra de progreso inferior).
5. Verificar que el JDK 21 esté configurado:  
   **File → Project Structure → SDK → Java 21**
6. Ejecutar la clase principal:  
   `SolicitudesSoporteApplication.java` → clic derecho → **Run**
7. La aplicación iniciará en: `http://localhost:8080`

---

## Endpoints disponibles

| Método | Endpoint                  | Descripción                        | Código éxito |
|--------|---------------------------|------------------------------------|--------------|
| GET    | `/api/solicitudes`        | Listar todas las solicitudes        | 200          |
| GET    | `/api/solicitudes/{id}`   | Consultar solicitud por ID          | 200          |
| POST   | `/api/solicitudes`        | Registrar nueva solicitud           | 201          |
| PUT    | `/api/solicitudes/{id}`   | Actualizar solicitud existente      | 200          |
| DELETE | `/api/solicitudes/{id}`   | Eliminar solicitud                  | 204          |

**Códigos de error:**
- `400` — Datos inválidos (validación fallida)
- `404` — Solicitud no encontrada
- `500` — Error interno controlado

---

## Ejemplos JSON

### Registrar solicitud (POST `/api/solicitudes`)

```json
{
  "asunto": "Computadora no enciende",
  "descripcion": "El equipo del área de ventas no enciende desde esta mañana.",
  "estado": "PENDIENTE",
  "nombreCliente": "María López",
  "correoCliente": "maria.lopez@empresa.com",
  "nombreTecnico": "Carlos Pérez"
}
```

### Respuesta exitosa (201 Created)

```json
{
  "id": 1,
  "asunto": "Computadora no enciende",
  "descripcion": "El equipo del área de ventas no enciende desde esta mañana.",
  "estado": "PENDIENTE",
  "nombreCliente": "María López",
  "correoCliente": "maria.lopez@empresa.com",
  "nombreTecnico": "Carlos Pérez"
}
```

### Actualizar solicitud (PUT `/api/solicitudes/1`)

```json
{
  "asunto": "Computadora no enciende - REVISADO",
  "descripcion": "Se detectó falla en la fuente de poder. En proceso de reparación.",
  "estado": "EN_PROCESO",
  "nombreCliente": "María López",
  "correoCliente": "maria.lopez@empresa.com",
  "nombreTecnico": "Carlos Pérez"
}
```

### Error de validación (400 Bad Request)

```json
{
  "codigo": 400,
  "mensaje": "Datos de entrada inválidos",
  "errores": {
    "asunto": "El asunto es obligatorio",
    "correoCliente": "El correo del cliente debe tener un formato válido"
  }
}
```

### Error 404 Not Found

```json
{
  "codigo": 404,
  "mensaje": "Solicitud con ID 999 no encontrada"
}
```

**Estados permitidos:** `PENDIENTE`, `EN_PROCESO`, `RESUELTA`

---

## Almacenamiento en memoria

Los datos se almacenan en una lista Java (`List<Solicitud>`) dentro de `SolicitudServiceImpl`. Esto significa:

- Los datos existen **únicamente mientras la aplicación está en ejecución**.
- Al reiniciar la aplicación, los datos se pierden (comportamiento esperado en esta versión académica).
- Los IDs se generan con un contador simple (`contadorId`) que inicia en 1 y se incrementa con cada solicitud registrada.
- No se utiliza base de datos, JPA ni ningún mecanismo de persistencia externo.

---

## Instrucciones para importar la colección Postman

1. Abrir **Postman**.
2. Hacer clic en **Import** (botón superior izquierdo).
3. Seleccionar **File** y buscar el archivo:
   ```
   postman/Solicitudes-Soporte-Tecnico.postman_collection.json
   ```
4. Hacer clic en **Import**.
5. La colección **"Solicitudes de Soporte Técnico"** aparecerá en el panel izquierdo.
6. Asegurarse de que la aplicación esté en ejecución en `http://localhost:8080` antes de ejecutar las pruebas.
7. Ejecutar las pruebas en el orden indicado (1 al 8).

> **Nota:** La prueba 7 (eliminar ID 1) debe ejecutarse antes que la prueba 8 (eliminar ID inexistente). La prueba 3 (consultar ID 1) debe ejecutarse antes de la prueba 7.

---

## Autor

Proyecto académico — Curso: Desarrollo de los Componentes del Negocio  
Ciclo 4 — ZEGEL IPAE
