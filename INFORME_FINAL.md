# 🌿 BIOSURApp — Informe Técnico y Documentación Final
**Asignatura:** Desarrollo de Aplicaciones Móviles (`DSY1105`) — Evaluación Final Transversal  
**Institución:** Duoc UC  

---

## 1. Portada y Datos del Proyecto

* **Nombre de la Aplicación:** `BIOSURApp`
* **Descripción del Problema:** Las empresas de servicios sanitarios y ambientales en terreno (como el mantenimiento y supervisión de baños químicos) enfrentan grandes desafíos operativos debido a la desconexión en zonas rurales o alejadas, la pérdida de información en papel, la falta de trazabilidad del personal y la ausencia de comunicación en tiempo real entre los supervisores en terreno y la gerencia central. **BIOSURApp** resuelve esta problemática mediante un sistema integral cliente-servidor con enfoque *Offline-First*, permitiendo registrar informes geolocalizados, gestionar personal, adjuntar evidencia fotográfica y sincronizar operaciones de forma centralizada.
* **Integrantes del Equipo:**
  * Integrante 1: `[Nombre Completo del Estudiante 1]` — N° de Equipo: `[XX]`
  * Integrante 2: `[Nombre Completo del Estudiante 2]` — N° de Equipo: `[XX]`
* **Enlaces de Interés:**
  * Repositorio GitHub (App Android): `https://github.com/Sebastia1111/Bio-Sur`
  * Repositorio GitHub (Backend Spring Boot): `https://github.com/Sebastia1111/biosur-backend`
  * Tablero Trello del Proyecto: `[Enlace a tu tablero Trello]`

---

## 2. Funcionalidades Principales y Control de Acceso (RBAC - Roles)

El sistema implementa un control de acceso basado en roles estrictamente diferenciados que adaptan dinámicamente la navegación y los permisos:

1. **`ADMIN` (Administrador / Empresa):**
   - **Vistas:** Acceso total a las 4 pestañas de la barra de navegación inferior (*Informes*, *Empleados*, *Panel Empresa*, *Ajustes*).
   - **Permisos:** Control absoluto. Es el único rol autorizado para crear cuentas de supervisores y gestionar (crear, editar, eliminar) el catálogo de empleados.
2. **`SUPERVISOR` (Supervisor de Terreno):**
   - **Vistas:** Acceso a *Informes*, *Empleados* (modo solo lectura) y *Ajustes*. El panel de empresa está oculto.
   - **Permisos:** Puede crear, editar y visualizar informes de terreno completos (selección de equipos, personal, GPS y cámara).
3. **`OPERARIO` (Personal Operativo):**
   - **Vistas:** Acceso únicamente a *Informes* y *Ajustes*.
   - **Permisos:** Puede visualizar sus labores y crear nuevos informes de terreno en su área asignada.
4. **`CLIENTE` (Auditor / Veedor Externo):**
   - **Vistas:** Acceso únicamente a *Informes* y *Ajustes*.
   - **Permisos:** Modo de **solo lectura estricto**. Los botones de creación de nuevos informes están ocultos, permitiendo exclusivamente la consulta y auditoría de los servicios emitidos.

### Flujos de Gestión de Cuenta y Terreno
* **Autenticación y Perfil:** Pantallas integradas en Jetpack Compose para *Login*, *Registro de Usuario* (con selector interactivo de roles), *Recuperación de Contraseña* y *Modificación de Perfil*.
* **Nuevo Informe de Terreno (*Wizard*):** Asistente guiado por pasos que captura fecha/hora, ubicación GPS automática, selección dinámica de equipos desde el catálogo local de Room, captura de evidencias fotográficas con la cámara, comentarios generales y visualización en tiempo real de una galería de fotos en miniatura antes de confirmar el reporte.

---

## 3. Arquitectura Técnica y Tecnologías

### A. Frontend Móvil (Android)
* **Lenguaje y UI:** Kotlin moderno, **Jetpack Compose** y **Material Design 3**, combinados con vistas tradicionales y `ViewBinding` para asegurar interoperabilidad segura.
* **Patrón Arquitectónico:** **MVVM estricto** (*Model-View-ViewModel*) junto al patrón Repositorio.
* **Programación Orientada a Objetos (POO):** Uso avanzado de clases selladas (`Sealed Class`) como `Resource<T>` (`Success`, `Error`, `Loading`) para el manejo polimórfico de estados asíncronos de red y base de datos.
* **Validaciones Desacopladas:** Toda la lógica de validación de formularios reside en el `AuthViewModel` y `ReportViewModel` utilizando `StateFlow`, comunicando visualmente los errores e íconos de advertencia en la UI mediante `AnimatedVisibility`.
* **Animaciones y Control de Excepciones:** Integración de animaciones fluidas (`AnimatedVisibility`, `animateContentSize`) y bloques `try-catch` controlados en los repositorios para garantizar resiliencia ante caídas de red.

### B. Persistencia Local vs. Remota
* **Base de Datos Local (Room / SQLite):** Funciona como caché primaria (*Offline-First*). Almacena el catálogo de empleados, equipos, materiales y borradores de informes directamente en el dispositivo, permitiendo operar sin conexión a internet en faenas rurales.
* **Base de Datos Remota (Spring Boot / JPA):** Persistencia centralizada en el servidor corporativo. Los repositorios intentan sincronizar en tiempo real mediante Retrofit y respaldan de forma transparente en Room ante cualquier interrupción de conectividad.

### C. Backend (Microservicios)
* **Stack:** Java 21, Spring Boot 3.2.5, Spring Data JPA, H2 Database (en memoria para desarrollo y pruebas).
* **Características:** Configurado con mapeo relacional de entidades en cascada, soporte CORS y manejo global de excepciones mediante controladores REST estándar.

---

## 4. Recursos Nativos del Dispositivo

1. **Cámara (CameraX):** 
   - Utilizada en el asistente de informes para capturar evidencia fotográfica en terreno de forma nativa.
   - *Permisos:* Requiere `android.permission.CAMERA` solicitada en tiempo de ejecución. Las imágenes se almacenan en el almacenamiento interno de la app y se vinculan a la base de datos mediante `MediaEntity`.
2. **Ubicación GPS (FusedLocationProviderClient):** 
   - Utilizada para georreferenciar automáticamente la latitud y longitud exacta donde se emite cada informe de terreno.
   - *Permisos:* Requiere `android.permission.ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`. Los datos de geoposición se inyectan directamente en la entidad del informe.

---

## 5. Documentación de Endpoints (Propios y API Externa)

### A. Microservicios Backend (Spring Boot — `http://localhost:8080/api/`)
| Método | Endpoint | Descripción |
|---|---|---|
| `POST` | `/api/users/login` | Validar credenciales de acceso y retornar rol |
| `POST` | `/api/users/register` | Registrar nuevo usuario (email, passwordHash, fullName, phone, role) |
| `POST` | `/api/users/recover-password` | Restablecer contraseña de usuario (email, newPassword) |
| `PUT` | `/api/users/{id}` | Actualizar perfil de usuario (fullName, phone, role) |
| `GET` | `/api/users` | Listar todos los usuarios del sistema |
| `GET` | `/api/employees` | Listar empleados registrados |
| `POST` | `/api/employees` | Crear nuevo empleado en catálogo |
| `PUT` | `/api/employees/{id}` | Actualizar datos de empleado |
| `DELETE` | `/api/employees/{id}` | Eliminar empleado del sistema |
| `GET` | `/api/reports` | Listar todos los informes de terreno |
| `GET` | `/api/reports/{id}` | Obtener detalle completo de un informe (con equipos, materiales, multimedia y personal) |
| `POST` | `/api/reports` | Sencronizar y registrar un nuevo informe de terreno |
| `DELETE` | `/api/reports/{id}` | Eliminar informe de terreno |

### B. Consumo de API Externa (Open-Meteo Weather API)
* **Servicio:** `ExternalApiService` (`https://api.open-meteo.com/`)
* **Endpoint:** `GET /v1/forecast?latitude={lat}&longitude={lon}&current_weather=true`
* **Propósito:** Consulta independiente y desacoplada de los microservicios propios, utilizada para obtener las condiciones meteorológicas en tiempo real de la ubicación GPS del terreno donde se realiza la inspección.

---

## 6. Pruebas Unitarias ($\ge$ 80% de Cobertura Lógica)

* **Herramientas:** JUnit 4 y MockK.
* **Ubicación:** `src/test/java/cl/biosur/app/` (`ValidationTest.kt`, `AuthViewModelTest.kt`).
* **Estrategia:** Se probaron de manera aislada las validaciones de formularios en ViewModels, reglas de negocio críticas (como el algoritmo de validación del RUT chileno y longitud de contraseñas), y las respuestas mockeadas de éxito/error de los repositorios frente a excepciones de red.

---

## 7. Generación del APK Firmado y Configuración

* **Configuración (`app/build.gradle.kts`):** Se configuró el bloque `signingConfigs` vinculado al build type de `release` utilizando una llave privada criptográfica de seguridad (`key.jks`).
* **Ubicación del Instalador:** `app/release/app-release.apk`.
* **Comando de Generación:**
  ```bash
  ./gradlew assembleRelease
  ```

---

## 8. Instrucciones de Ejecución Paso a Paso

1. **Levantar el Backend (Spring Boot):**
   - Abre la carpeta `biosur-backend` en **IntelliJ IDEA**.
   - Ejecuta la clase principal `BiosurBackendApplication.java` (o en la terminal ejecuta `./mvnw spring-boot:run`). El servidor iniciará en el puerto `8080`.
2. **Ejecutar la App Móvil (Android Studio):**
   - Abre la carpeta `BIOSURApp` en **Android Studio**.
   - Espera a que Gradle sincronice las dependencias.
   - Ejecuta la app en un emulador Android (API 26+) usando la dirección de red del emulador `http://10.0.2.2:8080/api/`.
3. **Ejecutar Pruebas Unitarias:**
   - En Android Studio, haz clic derecho sobre la carpeta `src/test` y selecciona **Run Tests**.

---
*Documentación técnica redactada para DSY1105 — Duoc UC*
