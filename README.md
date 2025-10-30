# API REST Spring Boot - Demo

Este es un proyecto demo de una API REST desarrollada con **Spring Boot** que implementa un sistema básico de gestión de usuarios y roles.

## 🚀 Características

- **Framework**: Spring Boot 3.4.2
- **Java**: Versión 21
- **Base de datos**: H2 (en memoria)
- **Seguridad**: Spring Security
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven

## 📋 Funcionalidades

- Gestión de usuarios (TM_USER)
- Sistema de roles (TM_ROLE)
- API REST para operaciones CRUD
- Consola H2 habilitada para desarrollo
- Inicialización automática de datos de prueba

## 🛠️ Tecnologías Utilizadas

- **Spring Boot Starter Web** - Para crear la API REST
- **Spring Boot Starter Data JPA** - Para el acceso a datos
- **Spring Boot Starter Security** - Para la seguridad
- **H2 Database** - Base de datos en memoria
- **Lombok** - Para reducir código boilerplate
- **Spring Boot DevTools** - Para desarrollo

## 🏃‍♂️ Cómo Ejecutar

### Prerrequisitos
- Java 21 o superior
- Maven 3.6 o superior

### Pasos para ejecutar

1. **Clonar el repositorio**
   ```bash
   git clone <url-del-repositorio>
   cd demo
   ```

2. **Compilar y ejecutar**
   ```bash
   mvn spring-boot:run
   ```

3. **Acceder a la aplicación**
   - API REST: `http://localhost:8080`
   - Consola H2: `http://localhost:8080/h2-console`

## 🔧 Configuración de Base de Datos

La aplicación usa H2 como base de datos en memoria con la siguiente configuración:

- **URL**: `jdbc:h2:mem:testdb`
- **Usuario**: `hugo`
- **Contraseña**: `1234`
- **Consola H2**: Habilitada en `/h2-console`

## 📡 Endpoints de la API

### Usuarios

- **GET** `/users` - Obtener todos los usuarios
- **POST** `/users` - Crear un nuevo usuario

### Ejemplo de uso

```bash
# Obtener todos los usuarios
curl -X GET http://localhost:8080/users

# Crear un nuevo usuario
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "nuevo_usuario",
    "password": "contraseña",
    "role": {
      "id": 1,
      "name": "admin"
    }
  }'
```

## 👤 Datos de Prueba

Al iniciar la aplicación se crean automáticamente:

- **Rol**: admin
- **Usuario**: admin / contraseña: 1234

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/example/demo/
│   │       ├── DemoApplication.java          # Clase principal
│   │       ├── config/
│   │       │   └── SecurityConfig.java       # Configuración de seguridad
│   │       ├── controller/
│   │       │   └── UserController.java       # Controlador REST
│   │       ├── model/
│   │       │   ├── TM_USER.java             # Entidad Usuario
│   │       │   └── TM_ROLE.java             # Entidad Rol
│   │       ├── repository/
│   │       │   ├── TMUserRepository.java     # Repositorio Usuario
│   │       │   └── TMRoleRepository.java     # Repositorio Rol
│   │       └── service/
│   │           └── DataInit.java            # Inicialización de datos
│   └── resources/
│       └── application.properties           # Configuración de la aplicación
└── test/
    └── java/
        └── com/example/demo/
            └── DemoApplicationTests.java    # Tests
```

## 🔒 Seguridad

La aplicación está configurada para **permitir acceso sin autenticación** a todos los endpoints para facilitar el desarrollo y testing. En un entorno de producción se debería implementar autenticación adecuada.

## 🛣️ Próximos Pasos

- [ ] Implementar autenticación JWT
- [ ] Agregar más endpoints CRUD
- [ ] Implementar validaciones
- [ ] Agregar tests unitarios
- [ ] Configurar base de datos persistente para producción

## 📝 Notas de Desarrollo

- La consola H2 está habilitada para facilitar el desarrollo
- Se muestran las consultas SQL en los logs (`spring.jpa.show-sql=true`)
- La base de datos se recrea en cada reinicio (base de datos en memoria)

## 🤝 Contribuir

1. Fork el proyecto
2. Crea tu feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la branch (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto es un demo educativo.