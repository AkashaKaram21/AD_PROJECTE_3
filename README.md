# AD_PROJECTE_3 — API REST amb MongoDB

## Descripció

API REST per gestionar usuaris d'un centre educatiu, construïda amb **Spring Boot** i **MongoDB**.

Els usuaris poden tenir tres rols: `TEACHER`, `STUDENT` i `FAMILIAR`, i poden tenir associat un **Perfil Acadèmic** embegut directament dins del document MongoDB.

---

## Tecnologies

- Java 17
- Spring Boot 3.2
- Spring Data MongoDB
- Docker (MongoDB + Mongo Express)
- Swagger / OpenAPI

---

## Estructura del projecte

```
com.ra5.projecte3
├── model/
│   ├── User.java              ← @Document (col·lecció "users")
│   ├── AcademicProfile.java   ← classe embeguda (NO @Document)
│   └── Role.java              ← enum: TEACHER, STUDENT, FAMILIAR
├── repository/
│   └── UserRepository.java    ← MongoRepository<User, String>
├── dto/
│   ├── UserResponseDTO.java
│   ├── UserRequestDTO.java
│   └── AcademicProfileDTO.java
├── mapper/
│   └── UserMapper.java        ← @Component
├── service/
│   └── UserService.java       ← @Service
└── controller/
    └── UserController.java    ← @RestController
```

---

## Com executar el projecte

### 1. Aixecar MongoDB amb Docker

```bash
docker-compose up -d
```

Això aixeca:
- **MongoDB** al port `27017`
- **Mongo Express** (interfície web) al port `8081` → http://localhost:8081
  - Usuari: `mongoexpressuser` / Contrasenya: `mongoexpresspass`

### 2. Executar l'aplicació Spring Boot

```bash
./mvnw spring-boot:run
```

L'aplicació estarà disponible a: http://localhost:8080

### 3. Documentació Swagger

Un cop l'app estigui en marxa: http://localhost:8080/swagger-ui.html

---

## Endpoints

| Mètode | URL | Descripció | Resposta |
|--------|-----|------------|----------|
| `GET` | `/api/users` | Llista tots els usuaris | 200 OK |
| `GET` | `/api/users/{id}` | Obté un usuari per ID | 200 OK / 404 |
| `GET` | `/api/users/role/{role}` | Filtra per rol | 200 OK |
| `GET` | `/api/users/username/{username}` | Busca per username | 200 OK / 404 |
| `POST` | `/api/users` | Crea un usuari nou | 201 CREATED / 409 |
| `PUT` | `/api/users/{id}` | Actualitza un usuari | 200 OK / 404 |
| `DELETE` | `/api/users/{id}` | Esborra un usuari | 204 NO CONTENT / 404 |

---

## Exemple de petició POST

```json
POST /api/users
{
  "firstName": "Anna",
  "lastName": "García",
  "email": "anna@escola.cat",
  "username": "anna.garcia",
  "password": "1234",
  "role": "STUDENT",
  "grade": "2n DAM",
  "course": "2024-2025",
  "observations": "Alumna destacada"
}
```

---

## Vídeo demostració

> 🎥 [Enllaç al vídeo de demostració](#)

---

## Autors

- Integrant 1 — Issues: 1, 2, 3, 4, 5
- Integrant 2 — Issues: 6, 7, 8, 9, 10
