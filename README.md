# BIOSUR App — Supervisión de Baños Químicos Sanitarios & Microservicios Cloud

Aplicación Android nativa (Kotlin) y Backend en Spring Boot (Java 21) desarrollada para la evaluación **DSY1105**, permitiendo el registro offline/online de informes de terreno, gestión de empleados y supervisión centralizada.

> **Stack Tecnológico:**
> - **Móvil (Cliente):** Kotlin · MVVM · Room (SQLite Offline-First) · Retrofit & OkHttp · Material 3 · Coroutines/Flow · CameraX · FusedLocationProvider.
> - **Backend (Servidor):** Java 21 · Spring Boot 3.x · Spring Data JPA · H2 / PostgreSQL.
> - **Testing:** JUnit 4 · Pruebas Unitarias de Lógica y Validaciones.

---

## 👥 Integrantes del Grupo
- **Benjamin Montanares , Sebastian Saavedra , Sebastian Orellana** (Desarrollo Móvil Android & Arquitectura MVVM)
 (Backend Spring Boot, Base de Datos & Pruebas)

---

## 🌐 Tabla de Endpoints (Microservicios & API Externa)

### 1. Microservicios Backend (Spring Boot — `http://localhost:8080/api/`)
| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/api/users` | Lista todos los usuarios del sistema |
| `POST` | `/api/users/login` | Valida credenciales de inicio de sesión |
| `POST` | `/api/users` | Registra un nuevo usuario / supervisor |
| `GET` | `/api/employees` | Obtiene el listado de empleados |
| `POST` | `/api/employees` | Registra un nuevo empleado |
| `PUT` | `/api/employees/{id}` | Actualiza los datos de un empleado |
| `DELETE` | `/api/employees/{id}` | Elimina un empleado |
| `GET` | `/api/reports` | Lista todos los informes de terreno |
| `GET` | `/api/reports/{id}` | Obtiene el detalle completo de un informe |
| `POST` | `/api/reports` | Sincroniza / crea un informe nuevo |
| `DELETE` | `/api/reports/{id}` | Elimina un informe |

### 2. API Externa (Open-Meteo Weather API — `https://api.open-meteo.com/`)
| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/v1/forecast` | Obtiene el clima actual según latitud y longitud para los informes en terreno |

---

## 🚀 Pasos para Ejecutar el Proyecto

### A. Levantar el Backend (Spring Boot)
1. Abre el proyecto backend **`biosur-backend`** en IntelliJ IDEA.
2. Ejecuta la clase principal `BiosurBackendApplication.java` o ejecuta en la terminal:
   ```bash
   ./mvnw spring-boot:run
   ```
3. El servidor iniciará en el puerto `8080`. Puedes revisar la consola H2 en `http://localhost:8080/h2-console`.

### B. Ejecutar la App Android (BIOSURApp)
1. Abre la carpeta `BIOSURApp` en **Android Studio**.
2. Espera a que Gradle sincronice todas las dependencias.
3. Conecta un emulador Android (con API 26+) y presiona **Run (▶)**.
4. La app se conectará automáticamente al backend mediante `http://10.0.2.2:8080/api/`.

> **Cuentas por defecto (precargadas al iniciar):**
> - **Empresa:** `admin@biosur.cl` | Contraseña: `biosur2024`
> - **Supervisor:** `supervisor@biosur.cl` | Contraseña: `biosur2024`

---

## 📦 Generación de APK Firmado (`.jks`)

Para generar el instalador oficial firmado de la aplicación para su entrega:

1. En Android Studio, ve al menú superior: **Build** ➔ **Generate Signed Bundle / APK...**
2. Selecciona **APK** y haz clic en **Next**.
3. En **Key store path**, haz clic en *Create new...* para generar tu archivo de llave privada (`.jks`):
   - **Key store path:** `C:\Users\TuUsuario\biosur-release-key.jks`
   - **Password:** Contraseña segura (ej: `biosur2024*`)
   - **Alias:** `biosur_key`
   - **Validity (years):** `25`
   - **Certificate:** Tu nombre y organización.
4. Selecciona la contraseña recién creada y haz clic en **Next**.
5. Selecciona el build variant **`release`** y marca las opciones:
   - `V1 (Jar Signature)`
   - `V2 (Full APK Signature Scheme)`
6. Haz clic en **Finish**.
7. Android Studio compilará y generará el archivo firmado en:
   `app/release/app-release.apk`

---

## 📋 Evidencias & Trello
- **Tablero Trello del Proyecto:** [Enlace a tu Trello aquí]
- **Evidencia APK Firmado:** Archivo `app-release.apk` ubicado en la carpeta release del proyecto.
- **Pruebas Unitarias:** Ejecutadas y aprobadas exitosamente (`ValidationTest`).
