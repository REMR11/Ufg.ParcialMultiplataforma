# Sistema de Gestión Universitaria (SysGestion)

API REST desarrollada con Spring Boot para la gestión integral de una institución educativa. Permite administrar estudiantes, profesores, cursos, matrículas y calificaciones con un sistema robusto de autenticación basado en JWT.

## 📋 Descripción

SysGestion es una aplicación backend que proporciona servicios completos para la administración académica:

- **Gestión de Usuarios**: Administración de estudiantes, profesores y administradores
- **Gestión de Cursos**: Creación y administración de cursos académicos
- **Matrículas**: Control de inscripciones de estudiantes en cursos
- **Calificaciones**: Sistema de evaluación y registro de notas
- **Reportes**: Generación de reportes en PDF y Excel
- **Autenticación JWT**: Sistema seguro de autenticación con tokens JWT

## 🛠️ Tecnologías

### Backend
- **Spring Boot 3.5.7**: Framework principal
- **Spring Security**: Seguridad y autenticación
- **Spring Data JPA**: Persistencia de datos
- **Hibernate**: ORM
- **H2 Database**: Base de datos en memoria/archivo (desarrollo)
- **Flyway**: Migraciones de base de datos

### Seguridad
- **JWT (JSON Web Tokens)**: Autenticación stateless
- **BCrypt**: Encriptación de contraseñas
- **Spring Security Filters**: Filtros de autenticación personalizados

### Documentación
- **SpringDoc OpenAPI 2.7.0**: Documentación interactiva de la API (Swagger UI)

### Generación de Reportes
- **iText 7.2.5**: Generación de documentos PDF
- **Apache POI 5.2.4**: Generación de archivos Excel (.xlsx)

### Utilidades
- **Lombok**: Reducción de boilerplate code
- **Bean Validation**: Validación de datos de entrada

### Testing
- **JUnit 5**: Framework de testing
- **Spring Boot Test**: Utilidades de testing
- **Spring Security Test**: Testing de seguridad

## 📁 Estructura del Proyecto

```
SysGestion/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/Parcial_Multiplataforma/SysGestion/
│   │   │       ├── config/              # Configuraciones
│   │   │       │   ├── OpenApiConfig.java
│   │   │       │   ├── PasswordInitializer.java
│   │   │       │   └── WebSecurityConfig.java
│   │   │       ├── controller/          # Controladores REST
│   │   │       │   ├── AuthController.java
│   │   │       │   ├── CourseController.java
│   │   │       │   ├── EnrollmentController.java
│   │   │       │   ├── GradeController.java
│   │   │       │   ├── ProfessorController.java
│   │   │       │   ├── ReportController.java
│   │   │       │   ├── StudentController.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       ├── dto/                 # Data Transfer Objects
│   │   │       │   ├── CourseDTO.java
│   │   │       │   ├── EnrollmentDTO.java
│   │   │       │   ├── GradeDTO.java
│   │   │       │   ├── LoginRequest.java
│   │   │       │   ├── LoginResponse.java
│   │   │       │   ├── ProfessorDTO.java
│   │   │       │   └── StudentDTO.java
│   │   │       ├── filter/              # Filtros personalizados
│   │   │       │   └── JwtAuthenticationFilter.java
│   │   │       ├── model/               # Entidades JPA
│   │   │       │   ├── Course.java
│   │   │       │   ├── Enrollment.java
│   │   │       │   ├── Grade.java
│   │   │       │   ├── Professor.java
│   │   │       │   ├── Role.java
│   │   │       │   ├── Student.java
│   │   │       │   └── User.java
│   │   │       ├── repository/          # Repositorios JPA
│   │   │       │   ├── CourseRepository.java
│   │   │       │   ├── EnrollmentRepository.java
│   │   │       │   ├── GradeRepository.java
│   │   │       │   ├── ProfessorRepository.java
│   │   │       │   ├── StudentRepository.java
│   │   │       │   └── UserRepository.java
│   │   │       ├── service/             # Lógica de negocio
│   │   │       │   ├── CourseService.java
│   │   │       │   ├── EnrollmentService.java
│   │   │       │   ├── GradeService.java
│   │   │       │   ├── JwtService.java
│   │   │       │   ├── ProfessorService.java
│   │   │       │   ├── ReportService.java
│   │   │       │   ├── StudentService.java
│   │   │       │   ├── TokenBlacklistService.java
│   │   │       │   └── UserDetailsServiceImpl.java
│   │   │       └── SysGestionApplication.java
│   │   └── resources/
│   │       ├── application.yaml        # Configuración de la aplicación
│   │       └── migration/              # Migraciones de base de datos
│   │           ├── V1__Create_tables.sql
│   │           └── V2__Insert_initial_data.sql
│   └── test/                           # Tests unitarios e integración
│       └── java/
│           └── com/Parcial_Multiplataforma/SysGestion/
├── pom.xml                             # Configuración Maven
└── README.md
```

## 🚀 Inicio Rápido

### Requisitos Previos

- **Java 21** o superior
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA, Eclipse, VS Code)

### Instalación

1. **Clonar el repositorio**
   ```bash
   git clone <url-del-repositorio>
   cd SysGestion
   ```

2. **Compilar el proyecto**
   ```bash
   mvn clean install
   ```

3. **Ejecutar la aplicación**
   ```bash
   mvn spring-boot:run
   ```

   O ejecutar el JAR:
   ```bash
   java -jar target/SysGestion-0.0.1-SNAPSHOT.jar
   ```

4. **Acceder a la aplicación**
   - API: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - H2 Console: `http://localhost:8080/h2-console`

### Configuración

La configuración principal se encuentra en `src/main/resources/application.yaml`:

```yaml
server:
  port: 8080

spring:
  profiles:
    active: dev
  
jwt:
  secret: your-super-secret-key-that-is-long-enough
  expiration: 86400000  # 24 horas
```

## 🔐 Autenticación

La API utiliza autenticación basada en **JWT (JSON Web Tokens)**. Todos los endpoints (excepto `/api/auth/**`) requieren autenticación.

### Flujo de Autenticación

1. **Login**: Obtener token JWT
   ```bash
   POST /api/auth/login
   Content-Type: application/json
   
   {
     "email": "admin@university.edu",
     "password": "admin123"
   }
   ```

2. **Respuesta**:
   ```json
   {
     "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
     "type": "Bearer",
     "email": "admin@university.edu",
     "role": "ADMIN"
   }
   ```

3. **Usar el token**: Incluir en el header de las peticiones
   ```
   Authorization: Bearer <token>
   ```

4. **Logout**: Invalidar el token
   ```bash
   POST /api/auth/logout
   Authorization: Bearer <token>
   ```

### Usuarios por Defecto

El sistema crea automáticamente tres usuarios iniciales:

| Email | Contraseña | Rol |
|-------|------------|-----|
| admin@university.edu | admin123 | ADMIN |
| professor@university.edu | prof123 | PROFESSOR |
| student@university.edu | student123 | STUDENT |

## 📡 Endpoints de la API

### Autenticación (`/api/auth`)

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|---------------|
| POST | `/api/auth/login` | Iniciar sesión y obtener token JWT | No |
| POST | `/api/auth/logout` | Cerrar sesión e invalidar token | Sí |

### Estudiantes (`/api/students`)

| Método | Endpoint | Descripción | Roles Permitidos |
|--------|----------|-------------|------------------|
| GET | `/api/students` | Listar todos los estudiantes | PROFESSOR, ADMIN, STUDENT |
| GET | `/api/students/{id}` | Obtener estudiante por ID | PROFESSOR, ADMIN, STUDENT |
| POST | `/api/students` | Crear nuevo estudiante | ADMIN |
| PUT | `/api/students/{id}` | Actualizar estudiante | ADMIN |
| DELETE | `/api/students/{id}` | Eliminar estudiante | ADMIN |

### Profesores (`/api/professors`)

| Método | Endpoint | Descripción | Roles Permitidos |
|--------|----------|-------------|------------------|
| GET | `/api/professors` | Listar todos los profesores | Autenticado |
| GET | `/api/professors/{id}` | Obtener profesor por ID | Autenticado |
| POST | `/api/professors` | Crear nuevo profesor | ADMIN |
| PUT | `/api/professors/{id}` | Actualizar profesor | ADMIN |
| DELETE | `/api/professors/{id}` | Eliminar profesor | ADMIN |

### Cursos (`/api/courses`)

| Método | Endpoint | Descripción | Roles Permitidos |
|--------|----------|-------------|------------------|
| GET | `/api/courses` | Listar todos los cursos | Autenticado |
| GET | `/api/courses/{id}` | Obtener curso por ID | Autenticado |
| POST | `/api/courses` | Crear nuevo curso | ADMIN |
| PUT | `/api/courses/{id}` | Actualizar curso | ADMIN |
| DELETE | `/api/courses/{id}` | Eliminar curso | ADMIN |

### Matrículas (`/api/enrollments`)

| Método | Endpoint | Descripción | Roles Permitidos |
|--------|----------|-------------|------------------|
| GET | `/api/enrollments` | Listar todas las matrículas | Autenticado |
| GET | `/api/enrollments/{id}` | Obtener matrícula por ID | Autenticado |
| GET | `/api/enrollments/student/{studentId}` | Matrículas de un estudiante | STUDENT, ADMIN |
| GET | `/api/enrollments/course/{courseId}` | Matrículas de un curso | Autenticado |
| POST | `/api/enrollments` | Crear nueva matrícula | STUDENT, ADMIN |
| DELETE | `/api/enrollments/{id}` | Eliminar matrícula | Autenticado |

### Calificaciones (`/api/grades`)

| Método | Endpoint | Descripción | Roles Permitidos |
|--------|----------|-------------|------------------|
| GET | `/api/grades` | Listar todas las calificaciones | PROFESSOR, ADMIN |
| GET | `/api/grades/{id}` | Obtener calificación por ID | PROFESSOR, ADMIN |
| GET | `/api/grades/enrollment/{enrollmentId}` | Calificaciones por matrícula | PROFESSOR, ADMIN |
| POST | `/api/grades` | Crear nueva calificación | PROFESSOR, ADMIN |
| PUT | `/api/grades/{id}` | Actualizar calificación | PROFESSOR, ADMIN |
| DELETE | `/api/grades/{id}` | Eliminar calificación | PROFESSOR, ADMIN |

### Reportes (`/api/reports`)

| Método | Endpoint | Descripción | Roles Permitidos |
|--------|----------|-------------|------------------|
| GET | `/api/reports/students/pdf` | Reporte PDF de estudiantes | ADMIN, PROFESSOR |
| GET | `/api/reports/courses/pdf` | Reporte PDF de cursos | ADMIN, PROFESSOR |
| GET | `/api/reports/grades/pdf` | Reporte PDF de calificaciones | ADMIN, PROFESSOR |
| GET | `/api/reports/students/excel` | Reporte Excel de estudiantes | ADMIN, PROFESSOR |
| GET | `/api/reports/courses/excel` | Reporte Excel de cursos | ADMIN, PROFESSOR |
| GET | `/api/reports/grades/excel` | Reporte Excel de calificaciones | ADMIN, PROFESSOR |

## 🗄️ Base de Datos

### Modelo de Datos

```
Users
├── Students (OneToOne)
├── Professors (OneToOne)
│
Courses
├── Professor (ManyToOne)
│
Enrollments
├── Student (ManyToOne)
├── Course (ManyToOne)
│
Grades
└── Enrollment (OneToOne)
```

### Entidades Principales

- **User**: Usuarios del sistema (ADMIN, PROFESSOR, STUDENT)
- **Student**: Estudiantes
- **Professor**: Profesores
- **Course**: Cursos académicos
- **Enrollment**: Matrículas de estudiantes en cursos
- **Grade**: Calificaciones de estudiantes

### Migraciones

Las migraciones de base de datos se gestionan con Flyway:

- `V1__Create_tables.sql`: Crea todas las tablas
- `V2__Insert_initial_data.sql`: Inserta datos iniciales

## 🧪 Testing

### Estructura de Tests

Los tests se encuentran en `src/test/java/com/Parcial_Multiplataforma/SysGestion/`:

```
test/
├── controller/          # Tests de controladores
│   ├── AuthControllerTest.java
│   ├── StudentControllerTest.java
│   ├── CourseControllerTest.java
│   └── ...
├── service/             # Tests de servicios
│   ├── StudentServiceTest.java
│   ├── CourseServiceTest.java
│   └── ...
├── repository/          # Tests de repositorios
│   ├── StudentRepositoryTest.java
│   └── ...
└── integration/         # Tests de integración
    └── ApiIntegrationTest.java
```

### Ejecutar Tests

```bash
# Todos los tests
mvn test

# Tests específicos
mvn test -Dtest=StudentControllerTest

# Con cobertura (requiere plugin)
mvn test jacoco:report
```

### Tipos de Tests Definidos

1. **Tests Unitarios de Servicios**
   - Validación de lógica de negocio
   - Manejo de excepciones
   - Transformaciones DTO ↔ Entity

2. **Tests de Controladores**
   - Endpoints REST
   - Códigos de respuesta HTTP
   - Validación de seguridad (roles)
   - Manejo de errores

3. **Tests de Repositorios**
   - Consultas JPA
   - Operaciones CRUD
   - Queries personalizadas

4. **Tests de Integración**
   - Flujo completo de endpoints
   - Autenticación y autorización
   - Transacciones de base de datos

5. **Tests de Seguridad**
   - Validación de tokens JWT
   - Control de acceso por roles
   - Filtros de autenticación

### Ejemplo de Test

```java
@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateStudent() throws Exception {
        StudentDTO dto = new StudentDTO();
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setEmail("john.doe@example.com");
        
        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(asJsonString(dto)))
                .andExpect(status().isCreated());
    }
}
```

## 📚 Documentación de la API

La documentación interactiva está disponible en Swagger UI:

- **URL**: `http://localhost:8080/swagger-ui.html`
- **API Docs JSON**: `http://localhost:8080/v3/api-docs`

Desde Swagger puedes:
- Ver todos los endpoints
- Probar los endpoints directamente
- Ver ejemplos de requests y responses
- Autenticarte con JWT

## 🔧 Configuración Avanzada

### Variables de Entorno

```bash
export PORT=8080
export JWT_SECRET=your-secret-key
export JWT_EXPIRATION=86400000
```

### Perfiles de Spring

- **dev**: Base de datos H2 en archivo
- **test**: Base de datos H2 en memoria

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## 📝 Ejemplos de Uso

### 1. Autenticarse y obtener token

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@university.edu",
    "password": "admin123"
  }'
```

### 2. Crear un estudiante (requiere ADMIN)

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{
    "firstName": "Juan",
    "lastName": "Pérez",
    "email": "juan.perez@example.com"
  }'
```

### 3. Obtener todos los cursos

```bash
curl -X GET http://localhost:8080/api/courses \
  -H "Authorization: Bearer <token>"
```

## 🐛 Solución de Problemas

### Error de checksum de Flyway

Si modificas una migración ya ejecutada:

```bash
# Eliminar base de datos y reiniciar
rm -rf ./data/university_db.mv.db
mvn spring-boot:run
```

### Error de autenticación

Verifica que:
- El token JWT sea válido y no esté expirado
- El token no esté en la lista negra (después de logout)
- El header `Authorization` tenga el formato: `Bearer <token>`

### Base de datos no se crea

Verifica la configuración en `application.yaml`:
```yaml
flyway:
  enabled: true
  locations: classpath:migration
  baseline-on-migrate: true
```

## 📄 Licencia

Este proyecto es parte de un trabajo académico.

## 👥 Autor

Desarrollado como proyecto parcial del ciclo 6 - Multiplataforma.

---

**Versión**: 1.0.0  
**Última actualización**: 2025

