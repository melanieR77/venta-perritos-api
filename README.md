# 🐶 API REST — Venta de Perritos
**Stack:** Java 21 · Spring Boot 3.2 · Spring Data JPA · SQLite · Lombok · Maven

---

## 🚀 Arranque rápido

```bash
# Compilar y ejecutar
cd perritos-api
mvn spring-boot:run

# O generar el JAR y ejecutarlo
mvn clean package -DskipTests
java -jar target/perritos-api-1.0.0.jar

# Servidor disponible en:
# http://localhost:8080/api
```

La base de datos `perritos.db` (SQLite) se crea automáticamente con datos de ejemplo al primer arranque.

---

## 🏗️ Arquitectura del Proyecto

```
src/main/java/com/ventaperritos/
│
├── PerritosApiApplication.java        ← Punto de entrada Spring Boot
│
├── model/                             ← Entidades JPA (tablas)
│   ├── Perrito.java                   ← Tabla principal
│   ├── Raza.java                      ← Catálogo de razas
│   ├── Vacuna.java                    ← Catálogo de vacunas
│   └── PerritoVacuna.java             ← Relación N:M perrito↔vacuna
│
├── repository/                        ← Capa de acceso a datos (Spring Data JPA)
│   ├── PerritoRepository.java
│   ├── RazaRepository.java
│   ├── VacunaRepository.java
│   └── PerritoVacunaRepository.java
│
├── service/                           ← Lógica de negocio
│   ├── PerritoService.java
│   ├── RazaService.java
│   └── VacunaService.java
│
├── controller/                        ← Endpoints REST
│   ├── PerritoController.java
│   ├── RazaController.java
│   └── VacunaController.java
│
├── dto/                               ← Objetos de transferencia de datos
│   ├── ApiResponse.java               ← Envelope estándar { success, data, mensaje }
│   ├── PerritoRequest.java            ← Body para crear/actualizar perrito
│   ├── VacunaAsignacionRequest.java   ← Body para asignar vacuna
│   └── EstadisticasResponse.java      ← DTO de estadísticas
│
├── exception/                         ← Manejo de errores
│   ├── ResourceNotFoundException.java
│   ├── BadRequestException.java
│   └── GlobalExceptionHandler.java    ← @RestControllerAdvice
│
└── config/
    ├── CorsConfig.java                ← CORS para Next.js
    └── DataSeeder.java                ← Datos iniciales de ejemplo
```

---

## 🗄️ Tabla `perritos` — Campos completos

| Campo             | Tipo        | Descripción                              |
|-------------------|-------------|------------------------------------------|
| id                | Long (PK)   | Identificador único                      |
| nombre            | String      | Nombre del cachorro *(requerido)*        |
| raza              | FK → Raza   | Raza del perrito                         |
| edadSemanas       | Integer     | Edad en semanas *(requerido)*            |
| genero            | MACHO/HEMBRA| Género *(requerido)*                     |
| color             | String      | Color del pelaje                         |
| pesoKg            | BigDecimal  | Peso en kilogramos                       |
| fechaNacimiento   | LocalDate   | Fecha de nacimiento                      |
| precio            | BigDecimal  | Precio de venta *(requerido)*            |
| moneda            | String      | Moneda (default: HNL)                    |
| disponible        | Boolean     | ¿Disponible para venta? (default: true)  |
| **tienePedigri**  | Boolean     | ¿Tiene pedigrí registrado?               |
| numeroPedigri     | String      | Número de registro de pedigrí            |
| **estaVacunado**  | Boolean     | ¿Está vacunado?                          |
| **desparasitado** | Boolean     | ¿Está desparasitado?                     |
| **microchip**     | Boolean     | ¿Tiene microchip?                        |
| numeroMicrochip   | String      | Número de microchip                      |
| notasSalud        | String      | Notas adicionales de salud               |
| descripcion       | String      | Descripción del cachorro                 |
| imagenUrl         | String      | URL de la imagen                         |
| createdAt         | LocalDateTime| Fecha de registro                       |
| updatedAt         | LocalDateTime| Última actualización                    |

---

## 📡 Endpoints

### Respuesta estándar
Todas las respuestas siguen el mismo envelope:
```json
{
  "success": true,
  "data": { ... },
  "mensaje": "Texto informativo",
  "timestamp": "2024-04-23T10:30:00"
}
```

---

### 🐕 Perritos

#### `GET /api/perritos` — Listar con filtros
```
Parámetros opcionales:
  ?razaId=1
  ?disponible=true
  ?genero=MACHO
  ?vacunado=true
  ?pedigri=true
  ?precioMin=5000&precioMax=12000
```

#### `POST /api/perritos` — Registrar nuevo perrito
```json
{
  "nombre": "Thor",
  "razaId": 1,
  "edadSemanas": 8,
  "genero": "MACHO",
  "color": "Dorado",
  "pesoKg": 3.5,
  "precio": 9000,
  "moneda": "HNL",
  "tienePedigri": true,
  "numeroPedigri": "PED-010",
  "estaVacunado": true,
  "desparasitado": true,
  "microchip": false,
  "descripcion": "Cachorro muy activo.",
  "fechaNacimiento": "2024-02-10"
}
```

#### `GET /api/perritos/{id}` — Obtener por ID
#### `PUT /api/perritos/{id}` — Actualización parcial (solo campos enviados)
#### `DELETE /api/perritos/{id}` — Eliminar

---

### 💉 Vacunas del Perrito

#### `GET /api/perritos/{id}/vacunas`
#### `POST /api/perritos/{id}/vacunas`
```json
{
  "vacunaId": 1,
  "fechaAplicacion": "2024-03-15",
  "dosis": "1ra dosis",
  "observaciones": "Sin reacciones adversas"
}
```
#### `DELETE /api/perritos/{id}/vacunas/{vacunaId}`

---

### 🦴 Razas
```
GET    /api/razas
POST   /api/razas       { "nombre": "Dálmata", "tamano": "GRANDE" }
GET    /api/razas/{id}
PUT    /api/razas/{id}
DELETE /api/razas/{id}
```

### 💊 Catálogo de Vacunas
```
GET    /api/vacunas
POST   /api/vacunas     { "nombre": "Lyme", "descripcion": "Protege contra Lyme" }
DELETE /api/vacunas/{id}
```

### 📊 Estadísticas
```
GET /api/estadisticas
```
Retorna: total perritos, disponibles, vendidos, con pedigrí, vacunados, precio promedio, distribución por raza y género.

---

## 🔗 Integración con Next.js

En `.env.local` del frontend:
```env
NEXT_PUBLIC_API_URL=http://localhost:8080
```

Ejemplo de uso en un componente:
```js
// Listar perritos disponibles
const res  = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/api/perritos?disponible=true`);
const json = await res.json();
const perritos = json.data;

// Registrar nuevo perrito
const res = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/api/perritos`, {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ nombre: 'Max', edadSemanas: 8, genero: 'MACHO', precio: 8500 })
});
```

---

## 🧪 Ejecutar Tests
```bash
mvn test
```
