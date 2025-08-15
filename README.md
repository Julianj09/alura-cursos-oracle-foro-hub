# 📚 Foro Hub - API REST con Spring Boot y MySQL

**Desafío Back End - Spring Boot + MySQL**  
![Badge-Spring.png](Badge-Spring.png)

Este proyecto es una API REST para la gestión de tópicos de un foro. Implementa un CRUD completo con persistencia en base de datos, validaciones, autenticación y control de acceso mediante JWT, siguiendo buenas prácticas de arquitectura y diseño.

---

## 🚀 Funcionalidades principales

### 1️⃣ Gestión de Tópicos (CRUD)
- **Crear Tópico** (POST `/topicos`)
    - Recibe título, mensaje, autor y curso en formato JSON.
    - Valida campos obligatorios y evita duplicados (mismo título y mensaje).
    - Guarda en la base de datos.

- **Listar Tópicos** (GET `/topicos`)
    - Retorna todos los tópicos con título, mensaje, fecha de creación, estado, autor y curso.
    - Soporta **paginación**, **orden por fecha** y **filtros** por curso/año (opcional).

- **Detalle de Tópico** (GET `/topicos/{id}`)
    - Muestra los datos completos de un tópico específico.
    - Valida existencia del ID.

- **Actualizar Tópico** (PUT `/topicos/{id}`)
    - Modifica los datos de un tópico existente.
    - Aplica las mismas reglas de validación que en creación.

- **Eliminar Tópico** (DELETE `/topicos/{id}`)
    - Elimina un tópico por ID (previa validación de existencia).

---

### 2️⃣ Autenticación y Seguridad
- Registro de usuarios y login con tabla `usuarios` en BD.
- **Spring Security** para proteger rutas.
- **JWT** (Auth0 Java JWT) para generación y validación de tokens.
- Control de acceso: solo usuarios autenticados pueden realizar operaciones CRUD.
- Filtro para validar token en cada solicitud.

---

### 3️⃣ Persistencia y Migraciones
- Base de datos **MySQL** con tablas `topicos` y `usuarios`.
- Migraciones automáticas con **Flyway**.
- Configuración en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/nombreBD
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
spring.jpa.hibernate.ddl-auto=none
spring.flyway.enabled=true
```

---

### 4️⃣ Pruebas de API
- Uso de **Postman** o **Insomnia** para probar endpoints.
- Casos de prueba:
    - CRUD de tópicos (correctos y con errores).
    - Autenticación y protección de rutas.
    - Token inválido o expirado.

---

## ⚙️ Instalación y configuración

### 1️⃣ Clonar el repositorio
```bash
git clone https://github.com/Julianj09/alura-cursos-oracle-foro-hub.git
cd alura-cursos-oracle-foro-hub
```

### 2️⃣ Configurar la base de datos MySQL
- Crear una base de datos llamada `foro_hub`.
- Modificar `src/main/resources/application.properties` con usuario y contraseña correctos.

### 3️⃣ Dependencias principales
El proyecto usa **Maven** y las siguientes dependencias clave:
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Security
- MySQL Driver
- Flyway Migration
- Lombok
- Validation
- Auth0 Java JWT

### 4️⃣ Ejecutar la aplicación
- Abrir el proyecto en **IntelliJ IDEA** o tu IDE preferido.
- Asegurarse que MySQL esté corriendo.
- Ejecutar la clase principal:
```bash
mvn spring-boot:run
```

---

## 📚 Tecnologías utilizadas
- **Java 17+**
- **Spring Boot 3**
- **MySQL 8+**
- **Spring Security + JWT**
- **Flyway Migration**
- **Lombok**
- **Maven**

---

## 📜 Licencia
Este proyecto está bajo la licencia **MIT**. Puedes usarlo, modificarlo y distribuirlo libremente, siempre que se mantenga el aviso de licencia original.

---

## ✉️ Contacto
Si quieres proponer mejoras o reportar errores, abre un issue en el repositorio o envíame un mensaje.
