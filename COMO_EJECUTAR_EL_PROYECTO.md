# 🚀 Guía de Ejecución e Integración: BIOSURApp (Mobile + Backend)

Esta guía contiene los pasos detallados para ejecutar el servicio Backend en **Spring Boot (Java 21)** y conectarlo con la **Aplicación Móvil en Android**.

---

## 📌 Paso 1: Levantar el Backend (Spring Boot)

1. Descomprime el archivo `biosur-backend-proyecto.zip`.
2. Abre la terminal de comandos (PowerShell, CMD o Terminal de IntelliJ/Android Studio) en la carpeta descomprimida `biosur-backend`.
3. Ejecuta el servidor según tu sistema operativo:

   * **En Windows (PowerShell / CMD):**
     ```powershell
     .\mvnw spring-boot:run
     ```
   * **En Mac / Linux / Git Bash:**
     ```bash
     ./mvnw spring-boot:run
     ```
4. **Verificación:** Cuando aparezca el mensaje `Started BiosurBackendApplication in X.XXX seconds`, el servicio backend estará escuchando activamente en el puerto **8080**.

---

## 📱 Paso 2: Configurar la URL Base en la App Móvil (Retrofit)

⚠️ **REGLA DE CONEXIÓN DE RED EN ANDROID:**

* **Si usas el Emulador de Android Studio:** No utilices `localhost` (ya que `localhost` se refiere al propio teléfono emulado). Debes usar la IP especial de loopback de Android:
  👉 **`http://10.0.2.2:8080/api/`**

* **Si usas un Dispositivo Físico (vía Wi-Fi):** Tu PC y el teléfono deben estar en la misma red Wi-Fi. Usa la IP local de tu PC:
  👉 **`http://192.168.X.X:8080/api/`** *(reemplaza por la IP de tu equipo)*

### Ejemplo en la clase de configuración de Retrofit (`RetrofitClient.kt`):

```kotlin
object RetrofitClient {
    // Para Emulador de Android Studio:
    private const val BASE_URL = "http://10.0.2.2:8080/api/"

    // Para Dispositivo Físico por Wi-Fi:
    // private const val BASE_URL = "http://192.168.1.15:8080/api/"

    val instance: BiosurApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BiosurApiService::class.java)
    }
}
```

---

## 📱 Paso 3: Abrir y Ejecutar la App Móvil en Android Studio

1. Abre el proyecto Android ("Bio-Sur") en **Android Studio**.
2. Selecciona tu emulador (ej. *Pixel 6 API 34*) o tu teléfono físico conectado mediante depuración USB.
3. Presiona el botón verde de **Run `app`** (`Shift + F10`).
4. Espera a que la app se instale y abra en el dispositivo.

---

## 📊 Paso 4: Inspección de la Base de Datos (H2 Console)

Puedes ver los datos registrados en tiempo real abriendo tu navegador e ingresando a:
👉 **`http://localhost:8080/h2-console`**

* **Driver Class:** `org.h2.Driver`
* **JDBC URL:** `jdbc:h2:mem:biosurdb`
* **User Name:** `sa`
* **Password:** *(dejar en blanco)*

---

## 🛠️ Resumen de Endpoints Disponibles de la API REST

### 1. Usuarios (`/api/users`)
* `POST /api/users/login` -> Iniciar sesión.
* `GET /api/users` -> Listar usuarios.
* `GET /api/users/{id}` -> Ver usuario por ID.
* `POST /api/users` -> Registrar usuario.
* `PUT /api/users/{id}` -> Actualizar usuario.
* `DELETE /api/users/{id}` -> Eliminar usuario.

### 2. Empleados (`/api/employees`)
* `GET /api/employees` -> Listar todos los empleados (admite filtro `?active=true`).
* `GET /api/employees/{id}` -> Ver empleado por ID.
* `POST /api/employees` -> Crear empleado.
* `PUT /api/employees/{id}` -> Actualizar empleado.
* `DELETE /api/employees/{id}` -> Eliminar empleado.

### 3. Reportes de Inspección (`/api/reports`)
* `GET /api/reports` -> Listar reportes (admite filtro `?status=SUBMITTED` o `?synced=true`).
* `GET /api/reports/{id}` -> Ver reporte por ID (incluye equipos, materiales, multimedia y personal).
* `POST /api/reports` -> Crear reporte con sus entidades hijas asociadas.
* `PUT /api/reports/{id}` -> Actualizar reporte.
* `DELETE /api/reports/{id}` -> Eliminar reporte.

---

## 🧪 Ejemplos de Carga Utilizada (JSON)

### 📩 Login Request (`POST /api/users/login`)
```json
{
  "email": "admin@biosur.cl",
  "password": "123"
}
```

### 📩 Crear Reporte Completo (`POST /api/reports`)
```json
{
  "title": "Inspección de Equipos Sector Sur",
  "date": "2026-11-29T19:30:00",
  "latitude": -33.4489,
  "longitude": -70.6693,
  "status": "SUBMITTED",
  "supervisorName": "Supervisor BIOSUR",
  "observations": "Se revisaron maquinarias y personal presente.",
  "synced": true,
  "equipment": [
    { "name": "Generador Diésel", "code": "GEN-01", "status": "OK", "hoursUsed": 12 }
  ],
  "materials": [
    { "name": "Aceite Hidráulico", "quantity": 20.0, "unit": "LTS", "observations": "Cambio de filtro" }
  ],
  "media": [
    { "fileName": "foto1.jpg", "fileType": "image/jpeg", "url": "https://storage/foto1.jpg", "description": "Vista frontal" }
  ],
  "personnel": [
    { "fullName": "Juan Pérez", "rut": "12345678-9", "role": "Operador", "hoursWorked": 8.0 }
  ]
}
```
*Desarrollado para DSY1105 — BIOSURApp*
