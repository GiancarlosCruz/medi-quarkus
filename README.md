# 🏥 MediQuarkus 


## 🏗️ Arquitectura

```
┌─────────────────────────────────────────────────────────────────┐
│                        CLIENTE / SWAGGER UI                     │
└───────────────────────────────┬─────────────────────────────────┘
                                │ HTTP
                                ▼
┌───────────────────────────────────────────────────────────────┐
│              mediquarkus  (:8080)                             │
│  REST API principal — pacientes, médicos, citas, diagnósticos │
│  BD: mediquarkus_db (PostgreSQL :5432)                        │
│  Integración: OpenFDA API                                     │
└───────────────────────────────────────────────────────────────┘
```
---

## 📁 Estructura de proyecto

```
mediquarkus/
├── docker-compose.yml            ← Infraestructura (PostgreSQL)
├── entity/          (Modelos de Base de Datos)
├── dto/             (Objetos de Transferencia de Datos)
│   ├── request/
│   └── response/
├── repository/      (Acceso a Datos)
├── service/         (Lógica de Negocio)
│   └── impl/
├── resource/        (Endpoints REST)
└── client/          (Clientes Externos)
└── exception/       (Excepciones)


```

---

## 🚀 Levantar el entorno

### 1. Infraestructura
```bash
docker-compose up -d
```

| Servicio            | URL                       | Descripción               |
|---------------------|---------------------------|---------------------------|
| PostgreSQL          | `localhost:5432`          | BD                        |


### 2. Arrancar servicio

```bash
# Terminal 
cd mediquarkus && ./mvnw quarkus:dev
```

| Servicio   | Swagger UI                              |
|------------|-----------------------------------------|
| api rest   | http://localhost:8080/q/swagger-ui      |


---

## 📡 Flujo completo paso a paso

### 1. Registrar médico
```bash
curl -s -X POST http://localhost:8080/api/medicos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Rosa", "apellido": "Flores",
    "especialidad": "Cardiología",
    "email": "rosa.flores@hospital.com",
    "telefono": "987000111"
  }' | jq
```

### 2. Registrar paciente
```bash
curl -s -X POST http://localhost:8080/api/pacientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Carlos", "apellido": "Quispe",
    "email": "carlos@example.com",
    "telefono": "987654321",
    "fechaNacimiento":"2022-03-10",
    "pais": "Peru"
  }' | jq
```

### 3. Agendar cita `cita.creada`
```bash
curl -s -X POST http://localhost:8080/api/citas \
  -H "Content-Type: application/json" \
  -d '{
    "pacienteId": 1, "medicoId": 1,
    "fecha": "2026-05-10", "hora": "09:00",
    "motivo": "Control de presión arterial"
  }' | jq
```

### 4. Completar cita `cita.completada`
```bash
curl -s -X PUT http://localhost:8080/api/citas/1/completar \
  -H "Content-Type: application/json" \
  -d '{
    "diagnostico": "Hipertensión leve",
    "tratamiento": "Dieta baja en sodio y ejercicio moderado",
    "medicamentos": "Enalapril 10mg"
  }' | jq
```

### 5. Consultar medicamento en OpenFDA
Para mis informacion de la Api: https://open.fda.gov/apis/
```bash
curl -s "http://localhost:8080/api/citas/medicamento?nombre=ibuprofen" | jq
```
