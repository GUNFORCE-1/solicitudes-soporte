# Sistema de Gestión de Solicitudes de Soporte Técnico

## Descripción

Proyecto académico desarrollado para el curso Desarrollo de los Componentes del Negocio.

Consiste en una API REST que permite registrar, consultar, actualizar y eliminar solicitudes de soporte técnico.

## Tecnologías utilizadas

- Java 21
- Spring Boot 3.3.5
- Maven
- IntelliJ IDEA
- Postman

## Funcionalidades

- Registrar solicitudes de soporte técnico.
- Listar todas las solicitudes.
- Consultar una solicitud por su ID.
- Actualizar una solicitud existente.
- Eliminar una solicitud.
- Validar los datos recibidos.
- Manejar errores y solicitudes inexistentes.

## Almacenamiento

Los datos se almacenan temporalmente en memoria mediante una colección Java. No se utiliza una base de datos.

Los registros se pierden cuando se detiene la aplicación.

## Ejecución del proyecto

1. Descargar o clonar el repositorio.
2. Abrir la carpeta del proyecto en IntelliJ IDEA.
3. Verificar que esté configurado Java 21.
4. Esperar a que Maven descargue las dependencias.
5. Ejecutar la clase `SolicitudesSoporteApplication`.

La aplicación utiliza el puerto 8080.

## Endpoints principales

| Método | Endpoint | Operación |
|---|---|---|
| GET | `/api/solicitudes` | Listar solicitudes |
| GET | `/api/solicitudes/{id}` | Consultar por ID |
| POST | `/api/solicitudes` | Registrar solicitud |
| PUT | `/api/solicitudes/{id}` | Actualizar solicitud |
| DELETE | `/api/solicitudes/{id}` | Eliminar solicitud |

## Pruebas

Se realizaron ocho pruebas funcionales utilizando Postman, verificando los resultados esperados para operaciones correctas, datos inválidos y solicitudes inexistentes.